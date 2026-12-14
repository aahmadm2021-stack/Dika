package com.dika.mobile.ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager.widget.AbstractC٠٩٨٦;
import com.tongdaxing.erban.databinding.LayoutWidgetHomeItemBinding;
import com.tongdaxing.erban.libcommon.ext.ॺलऎऑ;
import com.tongdaxing.erban.libcommon.glide.ञड़ख़ॡ;
import com.tongdaxing.erban.libcommon.glide.रझॵऋ;
import com.tongdaxing.erban.libcommon.widget.image.RecycledImageView;
import com.tongdaxing.erban.libcommon.widget.image.RecycledShapeableImageView;
import com.tongdaxing.xchat_core.R;
import com.tongdaxing.xchat_core.bean.home.CountryInfo;
import com.tongdaxing.xchat_core.bean.home.HomeRoom;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

@Metadata
public final class HomeItemView extends ConstraintLayout {

    public final LayoutWidgetHomeItemBinding f٧٠٧٢;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(context, "context");
        this.f٧٠٧٢ = LayoutWidgetHomeItemBinding.bind(LayoutInflater.from(context).inflate(R.layout.op, this, true));
    }

    private final void setRoomGameTypeBadge(int i) {
        RecycledImageView recycledImageView = this.f٧٠٧٢.ivGameBadge;
        if (i <= 0 || i > 6) {
            ॺलऎऑ.ङछॿश(recycledImageView);
            recycledImageView.setImageDrawable(null);
        } else {
            ॺलऎऑ.ङछॿश(recycledImageView);
            recycledImageView.setImageDrawable(null);
        }
    }

    public final void setupHomeItemInfo(HomeRoom homeRoom) {
        Intrinsics.checkNotNullParameter(homeRoom, "homeRoom");
        this.f٧٠٧٢.avatarBgIv.setImageResource(R.mipmap.ic_home_room_item_placeholder);
        m٦٥٣٦(homeRoom);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0020  */
    /* JADX WARN: Code duplicated, block: B:21:0x0044  */
    /* JADX WARN: Code duplicated, block: B:31:0x0068  */
    /* JADX WARN: Code duplicated, block: B:41:0x008c  */
    public final void m٦٥٣٦(HomeRoom homeRoom) {
        String roomLvIcon = homeRoom.getRoomLvIcon();
        LayoutWidgetHomeItemBinding layoutWidgetHomeItemBinding = this.f٧٠٧٢;
        if (roomLvIcon == null) {
            ॺलऎऑ.ङछॿश(layoutWidgetHomeItemBinding.ivLevel);
            Unit unit = Unit.ओथऱछ;
        } else {
            if (roomLvIcon.length() <= 0) {
                roomLvIcon = null;
            }
            if (roomLvIcon != null) {
                ॺलऎऑ.ढऒॶख़(layoutWidgetHomeItemBinding.ivLevel);
                if (रझॵऋ.थछबॼ(layoutWidgetHomeItemBinding.ivLevel, roomLvIcon) == null) {
                    ॺलऎऑ.ङछॿश(layoutWidgetHomeItemBinding.ivLevel);
                    Unit unit2 = Unit.ओथऱछ;
                }
            } else {
                ॺलऎऑ.ङछॿश(layoutWidgetHomeItemBinding.ivLevel);
                Unit unit3 = Unit.ओथऱछ;
            }
        }
        String anchorMissionLvIcon = homeRoom.getAnchorMissionLvIcon();
        if (anchorMissionLvIcon == null) {
            ॺलऎऑ.ङछॿश(layoutWidgetHomeItemBinding.icAnchorMissionLv);
            Unit unit4 = Unit.ओथऱछ;
        } else {
            if (anchorMissionLvIcon.length() <= 0) {
                anchorMissionLvIcon = null;
            }
            if (anchorMissionLvIcon != null) {
                ॺलऎऑ.ढऒॶख़(layoutWidgetHomeItemBinding.icAnchorMissionLv);
                if (रझॵऋ.थछबॼ(layoutWidgetHomeItemBinding.icAnchorMissionLv, anchorMissionLvIcon) == null) {
                    ॺलऎऑ.ङछॿश(layoutWidgetHomeItemBinding.icAnchorMissionLv);
                    Unit unit5 = Unit.ओथऱछ;
                }
            } else {
                ॺलऎऑ.ङछॿश(layoutWidgetHomeItemBinding.icAnchorMissionLv);
                Unit unit6 = Unit.ओथऱछ;
            }
        }
        String roomModeIcon = homeRoom.getRoomModeIcon();
        if (roomModeIcon == null) {
            ॺलऎऑ.ङछॿश(layoutWidgetHomeItemBinding.icRoomModelLv);
            Unit unit7 = Unit.ओथऱछ;
        } else {
            if (roomModeIcon.length() <= 0) {
                roomModeIcon = null;
            }
            if (roomModeIcon != null) {
                ॺलऎऑ.ढऒॶख़(layoutWidgetHomeItemBinding.icRoomModelLv);
                if (रझॵऋ.थछबॼ(layoutWidgetHomeItemBinding.icRoomModelLv, roomModeIcon) == null) {
                    ॺलऎऑ.ङछॿश(layoutWidgetHomeItemBinding.icRoomModelLv);
                    Unit unit8 = Unit.ओथऱछ;
                }
            } else {
                ॺलऎऑ.ङछॿश(layoutWidgetHomeItemBinding.icRoomModelLv);
                Unit unit9 = Unit.ओथऱछ;
            }
        }
        String hourCharmRankTopIcon = homeRoom.getHourCharmRankTopIcon();
        if (hourCharmRankTopIcon == null) {
            ॺलऎऑ.ङछॿश(layoutWidgetHomeItemBinding.icHourBadge);
            Unit unit10 = Unit.ओथऱछ;
        } else {
            if (hourCharmRankTopIcon.length() <= 0) {
                hourCharmRankTopIcon = null;
            }
            if (hourCharmRankTopIcon != null) {
                ॺलऎऑ.ढऒॶख़(layoutWidgetHomeItemBinding.icHourBadge);
                if (रझॵऋ.थछबॼ(layoutWidgetHomeItemBinding.icHourBadge, hourCharmRankTopIcon) == null) {
                    ॺलऎऑ.ङछॿश(layoutWidgetHomeItemBinding.icHourBadge);
                    Unit unit11 = Unit.ओथऱछ;
                }
            } else {
                ॺलऎऑ.ङछॿश(layoutWidgetHomeItemBinding.icHourBadge);
                Unit unit12 = Unit.ओथऱछ;
            }
        }
        ॺलऎऑ.ओठउख(layoutWidgetHomeItemBinding.ivPk, homeRoom.isIsPkRunning());
        RecycledImageView recycledImageView = layoutWidgetHomeItemBinding.ivRoomTag;
        layoutWidgetHomeItemBinding.countTv.setText(String.valueOf(homeRoom.getOnlineNum()));
        int type = homeRoom.getType();
        if (type == 3) {
            ॺलऎऑ.ढऒॶख़(layoutWidgetHomeItemBinding.rlTag);
            recycledImageView.setImageResource(R.mipmap.ko);
        } else if (type == 6 || type == 8) {
            ॺलऎऑ.ढऒॶख़(layoutWidgetHomeItemBinding.rlTag);
            recycledImageView.setImageResource(R.mipmap.kp);
        } else {
            ॺलऎऑ.ङछॿश(layoutWidgetHomeItemBinding.rlTag);
        }
        String nick = homeRoom.getNick();
        if (nick != null) {
            layoutWidgetHomeItemBinding.tvUserNick.setText(nick);
            layoutWidgetHomeItemBinding.tvUserNick.setVipGrade(Integer.valueOf(homeRoom.getVipGrade()));
        } else {
            layoutWidgetHomeItemBinding.tvUserNick.setText(homeRoom.getTitle());
        }
        layoutWidgetHomeItemBinding.tvUserTitle.setText(homeRoom.getTitle());
        layoutWidgetHomeItemBinding.tvUserTitle.setSelected(true);
        RecycledShapeableImageView recycledShapeableImageView = layoutWidgetHomeItemBinding.ivNationalFlag;
        CountryInfo countryInfo = homeRoom.getCountryInfo();
        ॺलऎऑ.ॺटॸऎ(recycledShapeableImageView, countryInfo != null ? countryInfo.getCountryIcon() : null);
    }

    public final void m٦٥٣٧(HomeRoom homeRoom, ञड़ख़ॡ r4) {
        Intrinsics.checkNotNullParameter(homeRoom, "homeRoom");
        Intrinsics.checkNotNullParameter(r4, "glideRequest");
        try {
            r4.m٣٩١١(this.f٧٠٧٢.avatarBgIv);
        } catch (Exception e) {
            AbstractC٠٩٨٦.m٢٩٢٥("exception_logging e.message=", e.getMessage(), "HomeItemView");
        }
        m٦٥٣٦(homeRoom);
    }

    public final void setBorder(int i) {
    }
}