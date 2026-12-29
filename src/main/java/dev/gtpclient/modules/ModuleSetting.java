package dev.gtpclient.modules;
import java.nio.charset.StandardCharsets;import java.util.*;import java.util.function.*;
/** Typed, validated setting primitive owned by a module. */
public final class ModuleSetting<T>{
 public enum Kind{BOOLEAN,INTEGER,DOUBLE,ENUM,MULTI_SELECT,COLOR,KEYBIND,STRING,TEXT_AREA,ITEM,BLOCK,ENTITY,POSITION,RANGE,LIST,GROUP}
 public record Position(double x,double y,double z){}
 public record NumericRange(double min,double max){public NumericRange{if(!Double.isFinite(min)||!Double.isFinite(max)||min>max)throw new IllegalArgumentException("Invalid range");}}
 private final String id,label,description;private final Kind kind;private final T defaultValue;private final Function<String,T> decoder;private final Function<T,String> encoder;private final Predicate<T> validator;private final List<String> options;private final List<ModuleSetting<?>> children=new ArrayList<>();private BooleanSupplier visibleWhen=()->true;private T value;private int optionCursor;private double minValue=Double.NaN,maxValue=Double.NaN;
 private ModuleSetting(String id,String label,String description,Kind kind,T initial,Function<String,T> decoder,Function<T,String> encoder,Predicate<T> validator,List<String> options){if(id==null||!id.matches("[a-zA-Z0-9_.-]+"))throw new IllegalArgumentException("Invalid setting id");this.id=id;this.label=label;this.description=description;this.kind=kind;defaultValue=initial;value=initial;this.decoder=decoder;this.encoder=encoder;this.validator=validator;this.options=List.copyOf(options);}
 public String id(){return id;}public String label(){return label;}public String description(){return description;}public Kind kind(){return kind;}public T value(){return value;}public T defaultValue(){return defaultValue;}public List<String> options(){return options;}public List<ModuleSetting<?>> children(){return List.copyOf(children);}public boolean visible(){return visibleWhen.getAsBoolean();}public ModuleSetting<T> visibleWhen(BooleanSupplier p){visibleWhen=p==null?()->true:p;return this;}public ModuleSetting<T> child(ModuleSetting<?> c){children.add(c);return this;}
 public ModuleSetting<T> bounds(double min,double max){minValue=min;maxValue=max;return this;}
 public boolean numeric(){return kind==Kind.INTEGER||kind==Kind.DOUBLE;}
 public double progress(){if(!numeric()||!Double.isFinite(minValue)||maxValue<=minValue)return 0;return Math.max(0,Math.min(1,(((Number)value).doubleValue()-minValue)/(maxValue-minValue)));}
 @SuppressWarnings("unchecked") public void setFromRatio(double ratio){if(!numeric()||!Double.isFinite(minValue)||maxValue<=minValue)return;double v=minValue+Math.max(0,Math.min(1,ratio))*(maxValue-minValue);if(kind==Kind.INTEGER)set((T)Integer.valueOf((int)Math.round(v)));else set((T)Double.valueOf(v));}
 @SuppressWarnings("unchecked") public void acceptInput(String raw){try{switch(kind){
 case BOOLEAN->set((T)parseBooleanStrict(raw));
 case INTEGER->set((T)Integer.valueOf(Integer.parseInt(raw.trim())));
 case DOUBLE->set((T)Double.valueOf(Double.parseDouble(raw.trim())));
 case ENUM,STRING,TEXT_AREA,ITEM,BLOCK,ENTITY->set((T)raw.trim());
 case COLOR->{String hex=raw.trim().replace("#","");long parsed=Long.parseLong(hex,16);if(hex.length()==6)parsed|=0xFF000000L;set((T)Integer.valueOf((int)parsed));}
 case KEYBIND->set((T)Integer.valueOf(Integer.parseInt(raw.trim())));
 case MULTI_SELECT->{Set<String> next=new LinkedHashSet<>();for(String part:raw.split(",")){String v=part.trim();if(!v.isEmpty())next.add(v);}set((T)Set.copyOf(next));}
 case LIST->{List<String> next=new ArrayList<>();for(String part:raw.split(",")){String v=part.trim();if(!v.isEmpty())next.add(v);}set((T)List.copyOf(next));}
 case POSITION->{String[] p=raw.split(",");if(p.length!=3)throw new IllegalArgumentException();set((T)new Position(Double.parseDouble(p[0].trim()),Double.parseDouble(p[1].trim()),Double.parseDouble(p[2].trim())));}
 case RANGE->{String[] p=raw.split(",");if(p.length!=2)throw new IllegalArgumentException();set((T)new NumericRange(Double.parseDouble(p[0].trim()),Double.parseDouble(p[1].trim())));}
 case GROUP->{}
 }}catch(RuntimeException ignored){}}
 public void set(T next){if(!validator.test(next))throw new IllegalArgumentException("Invalid value for "+id);value=next;}public void reset(){value=defaultValue;}public String serialize(){return encoder.apply(value);}public void deserialize(String raw){try{T v=decoder.apply(raw);if(validator.test(v))value=v;else reset();}catch(RuntimeException e){reset();}}
 private static Boolean parseBooleanStrict(String raw){String value=Objects.requireNonNull(raw).trim();if(value.equalsIgnoreCase("true"))return Boolean.TRUE;if(value.equalsIgnoreCase("false"))return Boolean.FALSE;throw new IllegalArgumentException("Expected true or false");}
 private static String enc(String s){return Base64.getUrlEncoder().withoutPadding().encodeToString(s.getBytes(StandardCharsets.UTF_8));}private static String dec(String s){return new String(Base64.getUrlDecoder().decode(s),StandardCharsets.UTF_8);}private static List<String> split(String s){if(s==null||s.isEmpty())return List.of();List<String> a=new ArrayList<>();for(String p:s.split("\\."))a.add(dec(p));return a;}private static String join(Iterable<String> a){List<String>b=new ArrayList<>();for(String s:a)b.add(enc(s));return String.join(".",b);}
 public static ModuleSetting<Boolean> bool(String i,String l,String d,boolean v){return new ModuleSetting<>(i,l,d,Kind.BOOLEAN,v,ModuleSetting::parseBooleanStrict,Object::toString,x->x!=null,List.of());}
 public static ModuleSetting<Integer> integer(String i,String l,String d,int v,int min,int max){return new ModuleSetting<>(i,l,d,Kind.INTEGER,v,Integer::parseInt,Object::toString,x->x!=null&&x>=min&&x<=max,List.of()).bounds(min,max);}
 public static ModuleSetting<Double> decimal(String i,String l,String d,double v,double min,double max){return new ModuleSetting<>(i,l,d,Kind.DOUBLE,v,Double::parseDouble,Object::toString,x->x!=null&&Double.isFinite(x)&&x>=min&&x<=max,List.of()).bounds(min,max);}
 public static ModuleSetting<String> choice(String i,String l,String d,String v,List<String> o){return new ModuleSetting<>(i,l,d,Kind.ENUM,v,ModuleSetting::dec,ModuleSetting::enc,o::contains,o);}
 public static ModuleSetting<Set<String>> multiSelect(String i,String l,String d,Set<String> v,List<String> o){return new ModuleSetting<>(i,l,d,Kind.MULTI_SELECT,Set.copyOf(v),s->Set.copyOf(ModuleSetting.split(s)),ModuleSetting::join,x->x!=null&&o.containsAll(x),o);}
 public static ModuleSetting<Integer> color(String i,String l,String d,int v){return new ModuleSetting<>(i,l,d,Kind.COLOR,v,Integer::parseUnsignedInt,Integer::toUnsignedString,x->x!=null,List.of());}
 public static ModuleSetting<Integer> keybind(String i,String l,String d,int v){return new ModuleSetting<>(i,l,d,Kind.KEYBIND,v,Integer::parseInt,Object::toString,x->x!=null&&x>=0&&x<=400,List.of());}
 public static ModuleSetting<String> text(String i,String l,String d,String v,boolean multi){return new ModuleSetting<>(i,l,d,multi?Kind.TEXT_AREA:Kind.STRING,v,ModuleSetting::dec,ModuleSetting::enc,x->x!=null&&x.length()<=8192,List.of());}
 public static ModuleSetting<String> selector(String i,String l,String d,Kind k,String v,List<String> o){if(k!=Kind.ITEM&&k!=Kind.BLOCK&&k!=Kind.ENTITY)throw new IllegalArgumentException("Invalid selector");return new ModuleSetting<>(i,l,d,k,v,ModuleSetting::dec,ModuleSetting::enc,x->x!=null&&(o.isEmpty()||o.contains(x)),o);}
 public static ModuleSetting<Position> position(String i,String l,String d,Position v){return new ModuleSetting<>(i,l,d,Kind.POSITION,v,s->{String[]p=s.split(",",-1);if(p.length!=3)throw new IllegalArgumentException();return new Position(Double.parseDouble(p[0]),Double.parseDouble(p[1]),Double.parseDouble(p[2]));},p->p.x()+","+p.y()+","+p.z(),p->p!=null&&Double.isFinite(p.x())&&Double.isFinite(p.y())&&Double.isFinite(p.z()),List.of());}
 public static ModuleSetting<NumericRange> range(String i,String l,String d,NumericRange v,double min,double max){return new ModuleSetting<>(i,l,d,Kind.RANGE,v,s->{String[]p=s.split(",",-1);if(p.length!=2)throw new IllegalArgumentException();return new NumericRange(Double.parseDouble(p[0]),Double.parseDouble(p[1]));},r->r.min()+","+r.max(),r->r!=null&&r.min()>=min&&r.max()<=max,List.of());}
 public static ModuleSetting<List<String>> list(String i,String l,String d,List<String> v){return new ModuleSetting<>(i,l,d,Kind.LIST,List.copyOf(v),ModuleSetting::split,ModuleSetting::join,x->x!=null&&x.size()<=256,List.of());}
 public String displayValue(){if(value==null)return "";if(value instanceof Set<?> s)return String.join(", ",s.stream().map(Object::toString).toList());if(value instanceof List<?> l)return String.join(", ",l.stream().map(Object::toString).toList());if(kind==Kind.COLOR&&value instanceof Integer c)return String.format("#%08X",c);return value.toString();}
 @SuppressWarnings("unchecked") public void cycle(int direction){if(direction==0)return;try{switch(kind){
 case BOOLEAN->set((T)Boolean.valueOf(!((Boolean)value)));
 case INTEGER->set((T)Integer.valueOf((Integer)value+direction));
 case DOUBLE->set((T)Double.valueOf((Double)value+direction*0.1));
 case ENUM,ITEM,BLOCK,ENTITY->{int i=options.indexOf(value);set((T)options.get(Math.floorMod(i+direction,options.size())));}
 case MULTI_SELECT->{if(options.isEmpty())break;optionCursor=Math.floorMod(optionCursor+direction,options.size());Set<String> next=new LinkedHashSet<>((Set<String>)value);String option=options.get(optionCursor);if(!next.add(option))next.remove(option);set((T)Set.copyOf(next));}
 case COLOR->set((T)Integer.valueOf(((Integer)value)+(direction*0x00050505)));
 default->{}
 }}catch(RuntimeException ignored){}}
 public static ModuleSetting<Void> group(String i,String l,String d){return new ModuleSetting<>(i,l,d,Kind.GROUP,null,s->null,x->"",x->true,List.of());}
}