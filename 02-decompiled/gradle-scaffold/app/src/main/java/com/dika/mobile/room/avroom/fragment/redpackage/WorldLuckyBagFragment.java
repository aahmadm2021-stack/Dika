package com.dika.mobile.room.avroom.fragment.redpackage;

import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥;
import com.dika.mobile.presenter.redpackage.IRedPackageView;
import com.dika.mobile.presenter.redpackage.RedPackagePresenter;
import com.dika.mobile.room.avroom.widget.rank.MarqueeTextView;
import com.dika.mobile.room.avroom.widget.redpackage.LuckyBagTypeView;
import com.google.android.material.internal.C٢٢٥٨;
import com.juxiao.androidx.widget.षग़य़ख;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.erban.libcommon.ext.थछबॼ;
import com.tongdaxing.erban.libcommon.glide.रझॵऋ;
import com.tongdaxing.xchat_core.R;
import com.tongdaxing.xchat_core.bean.user.UserInfo;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.छऎएध;
import kotlin.reflect.ऴइवम;
import kotlin.text.StringsKt;
import p١٥٢.AbstractC٣١٩٠;
import p٢٤٢.C٣٦٨٥;

@CreatePresenter(RedPackagePresenter.class)
@Metadata
public final class WorldLuckyBagFragment extends AbstractKeyEventCallbackC١٤٤٥<IRedPackageView, RedPackagePresenter> implements IRedPackageView {

    public static final /* synthetic */ ऴइवम[] f٤٦١٠;

    public static final C٣٦٨٥ f٤٦١١;

    public final थछबॼ f٤٦١٢ = new थछबॼ();

    public AppCompatTextView f٤٦١٣;

    public AppCompatTextView f٤٦١٤;

    public LuckyBagTypeView f٤٦١٥;

    public AppCompatImageView f٤٦١٦;

    public MarqueeTextView f٤٦١٧;

    public UserInfo f٤٦١٨;

    static {
        ऴइवम mutablePropertyReference1Impl = new MutablePropertyReference1Impl(WorldLuckyBagFragment.class, "_worldDelegate", "get_worldDelegate()Lcom/dika/mobile/room/dialog/packet/RoomLuckyBagDialogDelegate;", 0);
        छऎएध.ओथऱछ.getClass();
        f٤٦١٠ = new ऴइवम[]{mutablePropertyReference1Impl};
        f٤٦١١ = new C٣٦٨٥();
    }

    @Override // com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥
    public final int getRootLayoutId() {
        return R.layout.hp;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void initiate() {
        List<String> allRoomLuckyBagGolds = ((RedPackagePresenter) getMvpPresenter()).getAllRoomLuckyBagGolds();
        LuckyBagTypeView luckyBagTypeView = this.f٤٦١٥;
        if (luckyBagTypeView != null) {
            luckyBagTypeView.setupLuckyBagTypeView(allRoomLuckyBagGolds);
        }
        UserInfo currentUserInfo = ((RedPackagePresenter) getMvpPresenter()).getCurrentUserInfo();
        if (currentUserInfo != null) {
            String nick = currentUserInfo.getNick();
            Intrinsics.checkNotNullExpressionValue(nick, "getNick(...)");
            m٤٤٩٨(nick, (String) allRoomLuckyBagGolds.get(0));
            AppCompatImageView appCompatImageView = this.f٤٦١٦;
            String avatar = currentUserInfo.getAvatar();
            currentUserInfo.getGender();
            रझॵऋ.इॡॵग(appCompatImageView, avatar, true, 100);
            MarqueeTextView marqueeTextView = this.f٤٦١٧;
            if (marqueeTextView != null) {
                marqueeTextView.setFocusableInTouchMode(true);
            }
            MarqueeTextView marqueeTextView2 = this.f٤٦١٧;
            if (marqueeTextView2 != null) {
                marqueeTextView2.setFocusable(true);
            }
            MarqueeTextView marqueeTextView3 = this.f٤٦١٧;
            if (marqueeTextView3 != null) {
                marqueeTextView3.setSelected(true);
            }
        } else {
            currentUserInfo = null;
        }
        this.f٤٦١٨ = currentUserInfo;
        AppCompatTextView appCompatTextView = this.f٤٦١٤;
        if (appCompatTextView != null) {
            Locale locale = Locale.US;
            String string = getString(R.string.tv_send_redpackage_handing_fee_tips);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            appCompatTextView.setText(AbstractC٣١٩٠.m٩٧٩٩(new Object[]{Integer.valueOf(((RedPackagePresenter) getMvpPresenter()).doCalculateHandingFee((String) allRoomLuckyBagGolds.get(0)))}, 1, locale, string, "format(...)"));
        }
    }

    public final void onFindViews() {
        this.f٤٦١٥ = this.mView.findViewById(R.id.agg);
        this.f٤٦١٤ = this.mView.findViewById(R.id.b6w);
        this.f٤٦١٦ = this.mView.findViewById(R.id.bdb);
        this.f٤٦١٧ = this.mView.findViewById(R.id.tv_tip);
        this.f٤٦١٣ = this.mView.findViewById(R.id.b_y);
    }

    public final void onSetListener() {
        LuckyBagTypeView luckyBagTypeView = this.f٤٦١٥;
        if (luckyBagTypeView != null) {
            luckyBagTypeView.setOnItemSelectListener(new C٢٢٥٨(this, 24));
        }
        AppCompatTextView appCompatTextView = this.f٤٦١٣;
        if (appCompatTextView != null) {
            appCompatTextView.setOnClickListener(new षग़य़ख(this, 17));
        }
    }

    public final void m٤٤٩٨(String str, String str2) {
        String string = this.mContext.getString(R.string.room_lucky_bag_banner, new Object[]{str, str2});
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string);
        int i = StringsKt.पखऊय(string, str, 0, false, 6);
        int length = str.length() + i;
        if (i >= 0 && length <= string.length() && i < length) {
            spannableStringBuilder.setSpan(new ForegroundColorSpan(this.mContext.getColor(R.color.js)), i, length, 33);
        }
        MarqueeTextView marqueeTextView = this.f٤٦١٧;
        if (marqueeTextView != null) {
            marqueeTextView.setText(spannableStringBuilder);
        }
    }
}