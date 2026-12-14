package com.hl.cocos.bean;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata
public final class ModularWrapper {
    private final List<ModularInfo> gameList;
    private final Long version;

    /* JADX WARN: Illegal instructions before constructor call */
    public ModularWrapper() {
        Long l = null;
        this(l, l, 3, l);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ModularWrapper copy$default(ModularWrapper modularWrapper, Long l, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            l = modularWrapper.version;
        }
        if ((i & 2) != 0) {
            list = modularWrapper.gameList;
        }
        return modularWrapper.copy(l, list);
    }

    public final Long component1() {
        return this.version;
    }

    public final List<ModularInfo> component2() {
        return this.gameList;
    }

    public final ModularWrapper copy(Long l, List<ModularInfo> list) {
        return new ModularWrapper(l, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ModularWrapper)) {
            return false;
        }
        ModularWrapper modularWrapper = (ModularWrapper) obj;
        return Intrinsics.ओथऱछ(this.version, modularWrapper.version) && Intrinsics.ओथऱछ(this.gameList, modularWrapper.gameList);
    }

    public final List<ModularInfo> getGameList() {
        return this.gameList;
    }

    public final Long getVersion() {
        return this.version;
    }

    public int hashCode() {
        Long l = this.version;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        List<ModularInfo> list = this.gameList;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "ModularWrapper(version=" + this.version + ", gameList=" + this.gameList + ")";
    }

    public ModularWrapper(Long l, List<ModularInfo> list) {
        this.version = l;
        this.gameList = list;
    }

    public /* synthetic */ ModularWrapper(Long l, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : l, (i & 2) != 0 ? null : list);
    }
}