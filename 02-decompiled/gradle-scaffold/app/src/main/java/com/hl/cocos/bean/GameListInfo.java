package com.hl.cocos.bean;

import android.support.v4.media.session.इॡॵग;
import androidx.viewpager.widget.षग़य़ख;
import com.netease.nim.uikit.common.ui.recyclerview.adapter.IRecyclerView;
import com.netease.nim.uikit.contact.core.item.ItemTypes;
import com.netease.nim.uikit.robot.parser.elements.base.ElementTag;
import com.tongdaxing.xchat_core.manager.log.RoomEvent;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata
public final class GameListInfo {
    private final List<GameConfig> gameConfigs;
    private final String version;

    public GameListInfo(List<GameConfig> list, String str) {
        Intrinsics.checkNotNullParameter(str, ElementTag.ELEMENT_ATTRIBUTE_VERSION);
        this.gameConfigs = list;
        this.version = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GameListInfo copy$default(GameListInfo gameListInfo, List list, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            list = gameListInfo.gameConfigs;
        }
        if ((i & 2) != 0) {
            str = gameListInfo.version;
        }
        return gameListInfo.copy(list, str);
    }

    public final List<GameConfig> component1() {
        return this.gameConfigs;
    }

    public final String component2() {
        return this.version;
    }

    public final GameListInfo copy(List<GameConfig> list, String str) {
        Intrinsics.checkNotNullParameter(str, ElementTag.ELEMENT_ATTRIBUTE_VERSION);
        return new GameListInfo(list, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GameListInfo)) {
            return false;
        }
        GameListInfo gameListInfo = (GameListInfo) obj;
        return Intrinsics.ओथऱछ(this.gameConfigs, gameListInfo.gameConfigs) && Intrinsics.ओथऱछ(this.version, gameListInfo.version);
    }

    public final List<GameConfig> getGameConfigs() {
        return this.gameConfigs;
    }

    public final String getVersion() {
        return this.version;
    }

    public int hashCode() {
        List<GameConfig> list = this.gameConfigs;
        return this.version.hashCode() + ((list == null ? 0 : list.hashCode()) * 31);
    }

    public String toString() {
        return "GameListInfo(gameConfigs=" + this.gameConfigs + ", version=" + this.version + ")";
    }

    @Metadata
    public static final class GameConfig {
        private final long createTime;
        private final int enable;
        private final int gameMark;
        private final String gameName;
        private final String iconUrl;
        private final int id;
        private final int jointToken;
        private final String labelUrl;
        private final int msgVal;
        private final String nameAe;
        private final String namePt;
        private final String nameUs;
        private final String ratio;
        private final int roomType;
        private final int showType;
        private final int sizeType;
        private final String skipUrl;
        private final int sort;
        private final int timeZone;
        private final int type;
        private final int wealthLevel;

        public GameConfig(long j, int i, int i2, String str, String str2, int i3, int i4, String str3, int i5, String str4, String str5, String str6, int i6, int i7, int i8, String str7, int i9, int i10, int i11, int i12, String str8) {
            Intrinsics.checkNotNullParameter(str, "gameName");
            Intrinsics.checkNotNullParameter(str2, "iconUrl");
            Intrinsics.checkNotNullParameter(str3, "labelUrl");
            Intrinsics.checkNotNullParameter(str4, "nameAe");
            Intrinsics.checkNotNullParameter(str5, "namePt");
            Intrinsics.checkNotNullParameter(str6, "nameUs");
            Intrinsics.checkNotNullParameter(str7, "skipUrl");
            Intrinsics.checkNotNullParameter(str8, "ratio");
            this.createTime = j;
            this.enable = i;
            this.gameMark = i2;
            this.gameName = str;
            this.iconUrl = str2;
            this.id = i3;
            this.jointToken = i4;
            this.labelUrl = str3;
            this.msgVal = i5;
            this.nameAe = str4;
            this.namePt = str5;
            this.nameUs = str6;
            this.showType = i6;
            this.type = i7;
            this.sizeType = i8;
            this.skipUrl = str7;
            this.sort = i9;
            this.timeZone = i10;
            this.wealthLevel = i11;
            this.roomType = i12;
            this.ratio = str8;
        }

        public static /* synthetic */ GameConfig copy$default(GameConfig gameConfig, long j, int i, int i2, String str, String str2, int i3, int i4, String str3, int i5, String str4, String str5, String str6, int i6, int i7, int i8, String str7, int i9, int i10, int i11, int i12, String str8, int i13, Object obj) {
            String str9;
            int i14;
            long j2 = (i13 & 1) != 0 ? gameConfig.createTime : j;
            int i15 = (i13 & 2) != 0 ? gameConfig.enable : i;
            int i16 = (i13 & 4) != 0 ? gameConfig.gameMark : i2;
            String str10 = (i13 & 8) != 0 ? gameConfig.gameName : str;
            String str11 = (i13 & 16) != 0 ? gameConfig.iconUrl : str2;
            int i17 = (i13 & 32) != 0 ? gameConfig.id : i3;
            int i18 = (i13 & 64) != 0 ? gameConfig.jointToken : i4;
            String str12 = (i13 & RoomEvent.ROOM_TURNTABLE_BANNER) != 0 ? gameConfig.labelUrl : str3;
            int i19 = (i13 & 256) != 0 ? gameConfig.msgVal : i5;
            String str13 = (i13 & 512) != 0 ? gameConfig.nameAe : str4;
            String str14 = (i13 & 1024) != 0 ? gameConfig.namePt : str5;
            String str15 = (i13 & 2048) != 0 ? gameConfig.nameUs : str6;
            int i20 = (i13 & IRecyclerView.FETCHING_VIEW) != 0 ? gameConfig.showType : i6;
            long j3 = j2;
            int i21 = (i13 & 8192) != 0 ? gameConfig.type : i7;
            int i22 = (i13 & 16384) != 0 ? gameConfig.sizeType : i8;
            String str16 = (i13 & 32768) != 0 ? gameConfig.skipUrl : str7;
            int i23 = (i13 & 65536) != 0 ? gameConfig.sort : i9;
            int i24 = (i13 & ItemTypes.TEAMS.BASE) != 0 ? gameConfig.timeZone : i10;
            int i25 = (i13 & 262144) != 0 ? gameConfig.wealthLevel : i11;
            int i26 = (i13 & 524288) != 0 ? gameConfig.roomType : i12;
            if ((i13 & 1048576) != 0) {
                i14 = i26;
                str9 = gameConfig.ratio;
            } else {
                str9 = str8;
                i14 = i26;
            }
            return gameConfig.copy(j3, i15, i16, str10, str11, i17, i18, str12, i19, str13, str14, str15, i20, i21, i22, str16, i23, i24, i25, i14, str9);
        }

        public final long component1() {
            return this.createTime;
        }

        public final String component10() {
            return this.nameAe;
        }

        public final String component11() {
            return this.namePt;
        }

        public final String component12() {
            return this.nameUs;
        }

        public final int component13() {
            return this.showType;
        }

        public final int component14() {
            return this.type;
        }

        public final int component15() {
            return this.sizeType;
        }

        public final String component16() {
            return this.skipUrl;
        }

        public final int component17() {
            return this.sort;
        }

        public final int component18() {
            return this.timeZone;
        }

        public final int component19() {
            return this.wealthLevel;
        }

        public final int component2() {
            return this.enable;
        }

        public final int component20() {
            return this.roomType;
        }

        public final String component21() {
            return this.ratio;
        }

        public final int component3() {
            return this.gameMark;
        }

        public final String component4() {
            return this.gameName;
        }

        public final String component5() {
            return this.iconUrl;
        }

        public final int component6() {
            return this.id;
        }

        public final int component7() {
            return this.jointToken;
        }

        public final String component8() {
            return this.labelUrl;
        }

        public final int component9() {
            return this.msgVal;
        }

        public final GameConfig copy(long j, int i, int i2, String str, String str2, int i3, int i4, String str3, int i5, String str4, String str5, String str6, int i6, int i7, int i8, String str7, int i9, int i10, int i11, int i12, String str8) {
            Intrinsics.checkNotNullParameter(str, "gameName");
            Intrinsics.checkNotNullParameter(str2, "iconUrl");
            Intrinsics.checkNotNullParameter(str3, "labelUrl");
            Intrinsics.checkNotNullParameter(str4, "nameAe");
            Intrinsics.checkNotNullParameter(str5, "namePt");
            Intrinsics.checkNotNullParameter(str6, "nameUs");
            Intrinsics.checkNotNullParameter(str7, "skipUrl");
            Intrinsics.checkNotNullParameter(str8, "ratio");
            return new GameConfig(j, i, i2, str, str2, i3, i4, str3, i5, str4, str5, str6, i6, i7, i8, str7, i9, i10, i11, i12, str8);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof GameConfig)) {
                return false;
            }
            GameConfig gameConfig = (GameConfig) obj;
            return this.createTime == gameConfig.createTime && this.enable == gameConfig.enable && this.gameMark == gameConfig.gameMark && Intrinsics.ओथऱछ(this.gameName, gameConfig.gameName) && Intrinsics.ओथऱछ(this.iconUrl, gameConfig.iconUrl) && this.id == gameConfig.id && this.jointToken == gameConfig.jointToken && Intrinsics.ओथऱछ(this.labelUrl, gameConfig.labelUrl) && this.msgVal == gameConfig.msgVal && Intrinsics.ओथऱछ(this.nameAe, gameConfig.nameAe) && Intrinsics.ओथऱछ(this.namePt, gameConfig.namePt) && Intrinsics.ओथऱछ(this.nameUs, gameConfig.nameUs) && this.showType == gameConfig.showType && this.type == gameConfig.type && this.sizeType == gameConfig.sizeType && Intrinsics.ओथऱछ(this.skipUrl, gameConfig.skipUrl) && this.sort == gameConfig.sort && this.timeZone == gameConfig.timeZone && this.wealthLevel == gameConfig.wealthLevel && this.roomType == gameConfig.roomType && Intrinsics.ओथऱछ(this.ratio, gameConfig.ratio);
        }

        public final long getCreateTime() {
            return this.createTime;
        }

        public final int getEnable() {
            return this.enable;
        }

        public final int getGameMark() {
            return this.gameMark;
        }

        public final String getGameName() {
            return this.gameName;
        }

        public final String getIconUrl() {
            return this.iconUrl;
        }

        public final int getId() {
            return this.id;
        }

        public final int getJointToken() {
            return this.jointToken;
        }

        public final String getLabelUrl() {
            return this.labelUrl;
        }

        public final int getMsgVal() {
            return this.msgVal;
        }

        public final String getNameAe() {
            return this.nameAe;
        }

        public final String getNamePt() {
            return this.namePt;
        }

        public final String getNameUs() {
            return this.nameUs;
        }

        public final String getRatio() {
            return this.ratio;
        }

        public final int getRoomType() {
            return this.roomType;
        }

        public final int getShowType() {
            return this.showType;
        }

        public final int getSizeType() {
            return this.sizeType;
        }

        public final String getSkipUrl() {
            return this.skipUrl;
        }

        public final int getSort() {
            return this.sort;
        }

        public final int getTimeZone() {
            return this.timeZone;
        }

        public final int getType() {
            return this.type;
        }

        public final int getWealthLevel() {
            return this.wealthLevel;
        }

        public int hashCode() {
            return this.ratio.hashCode() + षग़य़ख.ओथऱछ(this.roomType, षग़य़ख.ओथऱछ(this.wealthLevel, षग़य़ख.ओथऱछ(this.timeZone, षग़य़ख.ओथऱछ(this.sort, इॡॵग.ञड़ख़ॡ(षग़य़ख.ओथऱछ(this.sizeType, षग़य़ख.ओथऱछ(this.type, षग़य़ख.ओथऱछ(this.showType, इॡॵग.ञड़ख़ॡ(इॡॵग.ञड़ख़ॡ(इॡॵग.ञड़ख़ॡ(षग़य़ख.ओथऱछ(this.msgVal, इॡॵग.ञड़ख़ॡ(षग़य़ख.ओथऱछ(this.jointToken, षग़य़ख.ओथऱछ(this.id, इॡॵग.ञड़ख़ॡ(इॡॵग.ञड़ख़ॡ(षग़य़ख.ओथऱछ(this.gameMark, षग़य़ख.ओथऱछ(this.enable, Long.hashCode(this.createTime) * 31, 31), 31), 31, this.gameName), 31, this.iconUrl), 31), 31), 31, this.labelUrl), 31), 31, this.nameAe), 31, this.namePt), 31, this.nameUs), 31), 31), 31), 31, this.skipUrl), 31), 31), 31), 31);
        }

        public String toString() {
            long j = this.createTime;
            int i = this.enable;
            int i2 = this.gameMark;
            String str = this.gameName;
            String str2 = this.iconUrl;
            int i3 = this.id;
            int i4 = this.jointToken;
            String str3 = this.labelUrl;
            int i5 = this.msgVal;
            String str4 = this.nameAe;
            String str5 = this.namePt;
            String str6 = this.nameUs;
            int i6 = this.showType;
            int i7 = this.type;
            int i8 = this.sizeType;
            String str7 = this.skipUrl;
            int i9 = this.sort;
            int i10 = this.timeZone;
            int i11 = this.wealthLevel;
            int i12 = this.roomType;
            String str8 = this.ratio;
            StringBuilder sb = new StringBuilder("GameConfig(createTime=");
            sb.append(j);
            sb.append(", enable=");
            sb.append(i);
            sb.append(", gameMark=");
            sb.append(i2);
            sb.append(", gameName=");
            sb.append(str);
            sb.append(", iconUrl=");
            sb.append(str2);
            sb.append(", id=");
            sb.append(i3);
            sb.append(", jointToken=");
            sb.append(i4);
            sb.append(", labelUrl=");
            sb.append(str3);
            sb.append(", msgVal=");
            sb.append(i5);
            sb.append(", nameAe=");
            sb.append(str4);
            तचएग.षग़य़ख.फ़घझओ(sb, ", namePt=", str5, ", nameUs=", str6);
            sb.append(", showType=");
            sb.append(i6);
            sb.append(", type=");
            sb.append(i7);
            sb.append(", sizeType=");
            sb.append(i8);
            sb.append(", skipUrl=");
            sb.append(str7);
            sb.append(", sort=");
            sb.append(i9);
            sb.append(", timeZone=");
            sb.append(i10);
            sb.append(", wealthLevel=");
            sb.append(i11);
            sb.append(", roomType=");
            sb.append(i12);
            return इॡॵग.घसथॼ(sb, ", ratio=", str8, ")");
        }

        public /* synthetic */ GameConfig(long j, int i, int i2, String str, String str2, int i3, int i4, String str3, int i5, String str4, String str5, String str6, int i6, int i7, int i8, String str7, int i9, int i10, int i11, int i12, String str8, int i13, DefaultConstructorMarker defaultConstructorMarker) {
            this(j, i, (i13 & 4) != 0 ? 0 : i2, str, str2, i3, i4, str3, i5, str4, str5, str6, i6, i7, i8, str7, i9, i10, i11, (i13 & 524288) != 0 ? 0 : i12, (i13 & 1048576) != 0 ? "" : str8);
        }
    }
}