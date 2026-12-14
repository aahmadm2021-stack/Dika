package com.hl.cocos.bean;

import com.tongdaxing.xchat_core.manager.log.RoomEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import तचएग.षग़य़ख;

@Metadata
public final class ModularInfo {
    private final Double aspectRatio;
    private final String conf;
    private final Integer gameMark;
    private final String gameName;
    private final Integer goldType;
    private final String iconUrl;
    private final Long packageSize;
    private final Integer showType;
    private final String skipUrl;
    private final String zipMd5;
    private final String zipUrl;

    public ModularInfo() {
        this(null, null, null, null, null, null, null, null, null, null, null, 2047, null);
    }

    public static /* synthetic */ ModularInfo copy$default(ModularInfo modularInfo, Integer num, String str, String str2, String str3, String str4, String str5, Long l, Double d, Integer num2, Integer num3, String str6, int i, Object obj) {
        if ((i & 1) != 0) {
            num = modularInfo.gameMark;
        }
        if ((i & 2) != 0) {
            str = modularInfo.gameName;
        }
        if ((i & 4) != 0) {
            str2 = modularInfo.iconUrl;
        }
        if ((i & 8) != 0) {
            str3 = modularInfo.skipUrl;
        }
        if ((i & 16) != 0) {
            str4 = modularInfo.zipUrl;
        }
        if ((i & 32) != 0) {
            str5 = modularInfo.zipMd5;
        }
        if ((i & 64) != 0) {
            l = modularInfo.packageSize;
        }
        if ((i & RoomEvent.ROOM_TURNTABLE_BANNER) != 0) {
            d = modularInfo.aspectRatio;
        }
        if ((i & 256) != 0) {
            num2 = modularInfo.showType;
        }
        if ((i & 512) != 0) {
            num3 = modularInfo.goldType;
        }
        if ((i & 1024) != 0) {
            str6 = modularInfo.conf;
        }
        Integer num4 = num3;
        String str7 = str6;
        Double d2 = d;
        Integer num5 = num2;
        String str8 = str5;
        Long l2 = l;
        String str9 = str4;
        String str10 = str2;
        return modularInfo.copy(num, str, str10, str3, str9, str8, l2, d2, num5, num4, str7);
    }

    public final Integer component1() {
        return this.gameMark;
    }

    public final Integer component10() {
        return this.goldType;
    }

    public final String component11() {
        return this.conf;
    }

    public final String component2() {
        return this.gameName;
    }

    public final String component3() {
        return this.iconUrl;
    }

    public final String component4() {
        return this.skipUrl;
    }

    public final String component5() {
        return this.zipUrl;
    }

    public final String component6() {
        return this.zipMd5;
    }

    public final Long component7() {
        return this.packageSize;
    }

    public final Double component8() {
        return this.aspectRatio;
    }

    public final Integer component9() {
        return this.showType;
    }

    public final ModularInfo copy(Integer num, String str, String str2, String str3, String str4, String str5, Long l, Double d, Integer num2, Integer num3, String str6) {
        return new ModularInfo(num, str, str2, str3, str4, str5, l, d, num2, num3, str6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ModularInfo)) {
            return false;
        }
        ModularInfo modularInfo = (ModularInfo) obj;
        return Intrinsics.ओथऱछ(this.gameMark, modularInfo.gameMark) && Intrinsics.ओथऱछ(this.gameName, modularInfo.gameName) && Intrinsics.ओथऱछ(this.iconUrl, modularInfo.iconUrl) && Intrinsics.ओथऱछ(this.skipUrl, modularInfo.skipUrl) && Intrinsics.ओथऱछ(this.zipUrl, modularInfo.zipUrl) && Intrinsics.ओथऱछ(this.zipMd5, modularInfo.zipMd5) && Intrinsics.ओथऱछ(this.packageSize, modularInfo.packageSize) && Intrinsics.ओथऱछ(this.aspectRatio, modularInfo.aspectRatio) && Intrinsics.ओथऱछ(this.showType, modularInfo.showType) && Intrinsics.ओथऱछ(this.goldType, modularInfo.goldType) && Intrinsics.ओथऱछ(this.conf, modularInfo.conf);
    }

    public final Double getAspectRatio() {
        return this.aspectRatio;
    }

    public final String getConf() {
        return this.conf;
    }

    public final Integer getGameMark() {
        return this.gameMark;
    }

    public final String getGameName() {
        return this.gameName;
    }

    public final Integer getGoldType() {
        return this.goldType;
    }

    public final String getIconUrl() {
        return this.iconUrl;
    }

    public final Long getPackageSize() {
        return this.packageSize;
    }

    public final Integer getShowType() {
        return this.showType;
    }

    public final String getSkipUrl() {
        return this.skipUrl;
    }

    public final String getZipMd5() {
        return this.zipMd5;
    }

    public final String getZipUrl() {
        return this.zipUrl;
    }

    public int hashCode() {
        Integer num = this.gameMark;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.gameName;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.iconUrl;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.skipUrl;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.zipUrl;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.zipMd5;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Long l = this.packageSize;
        int iHashCode7 = (iHashCode6 + (l == null ? 0 : l.hashCode())) * 31;
        Double d = this.aspectRatio;
        int iHashCode8 = (iHashCode7 + (d == null ? 0 : d.hashCode())) * 31;
        Integer num2 = this.showType;
        int iHashCode9 = (iHashCode8 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.goldType;
        int iHashCode10 = (iHashCode9 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str6 = this.conf;
        return iHashCode10 + (str6 != null ? str6.hashCode() : 0);
    }

    public final boolean isZipFile() {
        String str;
        String str2 = this.zipMd5;
        return str2 != null && (StringsKt.छबऩआ(str2) ^ true) && (str = this.zipUrl) != null && (StringsKt.छबऩआ(str) ^ true);
    }

    public String toString() {
        Integer num = this.gameMark;
        String str = this.gameName;
        String str2 = this.iconUrl;
        String str3 = this.skipUrl;
        String str4 = this.zipUrl;
        String str5 = this.zipMd5;
        Long l = this.packageSize;
        Double d = this.aspectRatio;
        Integer num2 = this.showType;
        Integer num3 = this.goldType;
        String str6 = this.conf;
        StringBuilder sb = new StringBuilder("ModularInfo(gameMark=");
        sb.append(num);
        sb.append(", gameName=");
        sb.append(str);
        sb.append(", iconUrl=");
        षग़य़ख.फ़घझओ(sb, str2, ", skipUrl=", str3, ", zipUrl=");
        षग़य़ख.फ़घझओ(sb, str4, ", zipMd5=", str5, ", packageSize=");
        sb.append(l);
        sb.append(", aspectRatio=");
        sb.append(d);
        sb.append(", showType=");
        sb.append(num2);
        sb.append(", goldType=");
        sb.append(num3);
        sb.append(", conf=");
        return षग़य़ख.ॿशऔठ(str6, sb, ")");
    }

    public ModularInfo(Integer num, String str, String str2, String str3, String str4, String str5, Long l, Double d, Integer num2, Integer num3, String str6) {
        this.gameMark = num;
        this.gameName = str;
        this.iconUrl = str2;
        this.skipUrl = str3;
        this.zipUrl = str4;
        this.zipMd5 = str5;
        this.packageSize = l;
        this.aspectRatio = d;
        this.showType = num2;
        this.goldType = num3;
        this.conf = str6;
    }

    public /* synthetic */ ModularInfo(Integer num, String str, String str2, String str3, String str4, String str5, Long l, Double d, Integer num2, Integer num3, String str6, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : num, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? null : str4, (i & 32) != 0 ? null : str5, (i & 64) != 0 ? null : l, (i & RoomEvent.ROOM_TURNTABLE_BANNER) != 0 ? null : d, (i & 256) != 0 ? null : num2, (i & 512) != 0 ? null : num3, (i & 1024) != 0 ? null : str6);
    }
}