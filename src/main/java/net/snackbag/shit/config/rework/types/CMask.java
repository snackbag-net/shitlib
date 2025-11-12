package net.snackbag.shit.config.rework.types;

import net.minecraft.registry.Registries;
import net.snackbag.tt20.config.rework.utils.Mask;
import net.snackbag.tt20.config.rework.utils.MaskType;

import java.util.List;

public class CMask extends CValue<Mask> {
    private final Mask defaultMask;
    private final MaskType defaultMaskType;
    private String[] maskStr;
    private Mask mask;
    private MaskType maskType;

    public CMask(String key, String comment, String[] maskStr, String maskType) {
        super(key, comment);

        this.maskStr = maskStr;
        this.defaultMask = new Mask(Registries.BLOCK, MaskType.fromString(maskType), List.of(maskStr));
        this.defaultMaskType = MaskType.fromString(maskType);
    }

    @Override
    public Mask get() {
        return mask;
    }

    public String[] getMaskStr() {
        return maskStr;
    }

    public void setMaskStr(String[] maskStr) {
        this.maskStr = maskStr;
    }

    @Override
    public void set(Mask mask) {
        this.mask = mask;
    }

    @Override
    public boolean isDefault() {
        return mask.getEntries().equals(defaultMask.getEntries()) && maskType == defaultMaskType;
    }
}
