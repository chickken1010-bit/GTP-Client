package dev.gtpclient.modules;

import org.junit.jupiter.api.Test;
import java.util.List;
import java.util.Set;
import static org.junit.jupiter.api.Assertions.*;

class ModuleSettingTest {
    @Test void booleanInputRejectsInvalidValuesWithoutChangingState() {
        ModuleSetting<Boolean> setting=ModuleSetting.bool("enabled","Enabled","test",true);
        setting.acceptInput("not-a-boolean");
        assertTrue(setting.value());
        setting.acceptInput("false");
        assertFalse(setting.value());
        setting.deserialize("not-a-boolean");
        assertTrue(setting.value());
        setting.deserialize("true");
        assertTrue(setting.value());
    }

    @Test void integerSliderClampsAndSerializes() {
        ModuleSetting<Integer> s=ModuleSetting.integer("range","Range","test",25,0,100);
        s.setFromRatio(0.75);
        assertEquals(75,s.value());
        String saved=s.serialize();
        s.set(10);
        s.deserialize(saved);
        assertEquals(75,s.value());
        assertThrows(IllegalArgumentException.class,()->s.set(101));
    }

    @Test void decimalSliderUsesDeclaredBounds() {
        ModuleSetting<Double> s=ModuleSetting.decimal("opacity","Opacity","test",0.5,0.0,1.0);
        s.setFromRatio(0.2);
        assertEquals(0.2,s.value(),0.000001);
        assertTrue(s.progress()>0.19&&s.progress()<0.21);
    }

    @Test void multiSelectRoundTripsAndRejectsUnknownOptions() {
        ModuleSetting<Set<String>> s=ModuleSetting.multiSelect("blocks","Blocks","test",Set.of("stone"),List.of("stone","dirt","deepslate"));
        s.cycle(1);
        assertTrue(s.value().contains("dirt"));
        String saved=s.serialize();
        s.set(Set.of("stone"));
        s.deserialize(saved);
        assertEquals(Set.of("stone","dirt"),s.value());
        assertThrows(IllegalArgumentException.class,()->s.set(Set.of("not_a_block")));
    }

    @Test void textListPositionAndRangeAcceptInput() {
        ModuleSetting<String> text=ModuleSetting.text("note","Note","test","old",false);
        text.acceptInput("new value");
        assertEquals("new value",text.value());
        ModuleSetting<List<String>> list=ModuleSetting.list("items","Items","test",List.of());
        list.acceptInput("stone, dirt");
        assertEquals(List.of("stone","dirt"),list.value());
        ModuleSetting<ModuleSetting.Position> pos=ModuleSetting.position("pos","Position","test",new ModuleSetting.Position(0,0,0));
        pos.acceptInput("1.5, 64, -3");
        assertEquals(new ModuleSetting.Position(1.5,64,-3),pos.value());
        ModuleSetting<ModuleSetting.NumericRange> range=ModuleSetting.range("range2","Range","test",new ModuleSetting.NumericRange(2,8),0,16);
        range.acceptInput("4, 12");
        assertEquals(new ModuleSetting.NumericRange(4,12),range.value());
    }

    @Test void nestedConditionalSettingsRespectVisibility() {
        ModuleSetting<Boolean> enabled=ModuleSetting.bool("advanced","Advanced","test",false);
        ModuleSetting<Integer> child=ModuleSetting.integer("depth","Depth","test",4,1,16).visibleWhen(enabled::value);
        ModuleSetting<Void> group=ModuleSetting.group("group","Group","test").child(child);
        assertFalse(child.visible());
        enabled.set(true);
        assertTrue(child.visible());
        assertEquals(1,group.children().size());
    }
}
