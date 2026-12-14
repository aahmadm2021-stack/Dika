package com.dika.mobile.ui.me.user.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.InputFilter;
import android.util.Log;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.room.coroutines.C٠٨٧٠;
import com.blankj.utilcode.util.C١٣٠٧;
import com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣;
import com.dika.mobile.ui.login.activity.SelectCountryActivity;
import com.dika.mobile.ui.me.presenter.MinePresenter;
import com.juxiao.androidx.widget.AppToolBar;
import com.luck.picture.lib.config.PictureMimeType;
import com.luck.picture.lib.entity.LocalMedia;
import com.tongdaxing.erban.databinding.ActivityUserInfoModifyBinding;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.xchat_core.R;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.bean.home.CountryInfo;
import com.tongdaxing.xchat_core.bean.user.UserInfo;
import com.tongdaxing.xchat_core.bean.user.UserPhoto;
import com.tongdaxing.xchat_core.bean.user.VipDetailInfo;
import com.tongdaxing.xchat_core.bean.vip.VipGradeInfo;
import com.tongdaxing.xchat_core.file.IFileCore;
import com.tongdaxing.xchat_core.file.IFileCoreClient;
import com.tongdaxing.xchat_core.photo.IPhotoCore;
import com.tongdaxing.xchat_core.photo.IPhotoCoreClient;
import com.tongdaxing.xchat_core.user.IUserClient;
import com.tongdaxing.xchat_core.user.IUserCore;
import com.tongdaxing.xchat_core.vip.IVipClient;
import com.tongdaxing.xchat_core.vip.IVipCore;
import com.tongdaxing.xchat_framework.coremanager.CoreEvent;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import com.tongdaxing.xchat_framework.util.util.TimeUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Locale;
import java.util.regex.Pattern;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import p١١٤.InterfaceC٣٠٣٢;
import p١٥٢.AbstractC٣١٩٠;
import p١٨٩.InterfaceC٣٣٨٧;
import p٢٠٤.C٣٤٨١;
import p٢٠٤.InterfaceC٣٤٨٠;
import p٢٨٤.AbstractC٣٨٦٨;

@CreatePresenter(MinePresenter.class)
@Metadata
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: VIP / CP / Paid Tier
 * Detected Roles: Self / Owner View, VIP / Noble / CP Couple / Paid Access
 * Domain Role Signals: vipGrade
 * Key Role Branches:
 *   - L1167 [VIP / CP / Paid]: if (vipGrade2 <= vipGrade) {
 */
public final class UserInfoModifyActivity extends AbstractViewOnClickListenerC١٤٤٣ implements View.OnClickListener, InterfaceC٣٣٨٧, InterfaceC٣٠٣٢, ॺॵॶॴ.ओथऱछ, InterfaceC٣٤٨٠ {

    public static final /* synthetic */ int f٦٦٢٩ = 0;

    public VipGradeInfo f٦٦٣٠;

    public VipGradeInfo f٦٦٣٢;

    public int f٦٦٣٤;

    public ActivityUserInfoModifyBinding f٦٦٣٥;

    public long f٦٦٣٧;

    public UserInfo f٦٦٣٨;

    public final String f٦٦٣٦ = "UserInfoModifyUploadAvatar";

    public final String f٦٦٣٩ = "UserInfoModifyUploadBg";

    public final Object f٦٦٣١ = kotlin.ॺटॸऎ.ओथऱछ(LazyThreadSafetyMode.NONE, new C٠٨٧٠(this, 8));

    public final Pattern f٦٦٣٣ = Pattern.compile("|\t|\r|\n");

    @Override // com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public final void onActivityResult(int i, int i2, Intent intent) {
        CountryInfo countryInfo;
        if (intent != null) {
            CountryInfo countryInfo2 = null;
            Intent intent2 = i2 == -1 ? intent : null;
            if (intent2 != null) {
                if (i == 4) {
                    String stringExtra = intent2.getStringExtra("content");
                    UserInfo userInfo = new UserInfo();
                    userInfo.setUid(((IAuthCore) CoreManager.getCore(IAuthCore.class)).getCurrentUid());
                    userInfo.setUserDesc(stringExtra);
                    ActivityUserInfoModifyBinding activityUserInfoModifyBinding = this.f٦٦٣٥;
                    if (activityUserInfoModifyBinding == null) {
                        Intrinsics.थछबॼ("_binding");
                        throw null;
                    }
                    activityUserInfoModifyBinding.tvDesc.setText(stringExtra);
                    IUserCore core = CoreManager.getCore(IUserCore.class);
                    if (core != null) {
                        core.requestUpdateUserInfo(userInfo);
                    }
                } else if (i == 10001) {
                    CountryInfo parcelableExtra = intent2.getParcelableExtra("selectedCountry");
                    UserInfo userInfo2 = this.f٦٦٣٨;
                    if (userInfo2 != null && (countryInfo = userInfo2.getCountryInfo()) != null) {
                        if (parcelableExtra != null && !countryInfo.getCountryShort().equals(parcelableExtra.getCountryShort())) {
                            countryInfo2 = countryInfo;
                        }
                        if (countryInfo2 != null) {
                            UserInfo userInfo3 = new UserInfo();
                            userInfo3.setUid(this.f٦٦٣٧);
                            userInfo3.setCountryInfo(parcelableExtra);
                            IUserCore core2 = CoreManager.getCore(IUserCore.class);
                            if (core2 != null) {
                                core2.requestUpdateUserInfo(userInfo3);
                            }
                        }
                    }
                }
            }
        }
        super.onActivityResult(i, i2, intent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ActivityUserInfoModifyBinding activityUserInfoModifyBindingInflate = ActivityUserInfoModifyBinding.inflate(getLayoutInflater());
        this.f٦٦٣٥ = activityUserInfoModifyBindingInflate;
        setContentView(activityUserInfoModifyBindingInflate.getRoot());
        this.f٦٦٣٧ = getIntent().getLongExtra("USER_ID", 0L);
        IUserCore core = CoreManager.getCore(IUserCore.class);
        this.f٦٦٣٨ = core != null ? core.getCacheUserInfoByUid(this.f٦٦٣٧) : null;
        ActivityUserInfoModifyBinding activityUserInfoModifyBinding = this.f٦٦٣٥;
        if (activityUserInfoModifyBinding == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        AppToolBar appToolBar = activityUserInfoModifyBinding.toolbar;
        appToolBar.getTvTitle().getPaint().setFakeBoldText(true);
        back(appToolBar);
        ActivityUserInfoModifyBinding activityUserInfoModifyBinding2 = this.f٦٦٣٥;
        if (activityUserInfoModifyBinding2 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        activityUserInfoModifyBinding2.tvNick.setFilters(new InputFilter.LengthFilter[]{new InputFilter.LengthFilter(30)});
        CoreManager.getCore(IVipCore.class).getVipGrade(((com.tongdaxing.erban.libcommon.base.ओथऱछ) this).TAG, 3);
        CoreManager.getCore(IVipCore.class).getVipGrade(((com.tongdaxing.erban.libcommon.base.ओथऱछ) this).TAG, 4);
        m٦٢٦٣(this.f٦٦٣٨);
        ActivityUserInfoModifyBinding activityUserInfoModifyBinding3 = this.f٦٦٣٥;
        if (activityUserInfoModifyBinding3 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        final int i = 0;
        activityUserInfoModifyBinding3.gRoot.setOnClickListener(new View.OnClickListener(this) { // from class: com.dika.mobile.ui.me.user.activity.छबऩआ

            public final /* synthetic */ UserInfoModifyActivity f٦٦٧٤;

            {
                this.f٦٦٧٤ = this;
            }

            public final void onClick(View view) throws IllegalStateException, IllegalArgumentException {
                Context context = this.f٦٦٧٤;
                switch (i) {
                    case 0:
                        int i2 = UserInfoModifyActivity.f٦٦٢٩;
                        context.m٦٢٦٢();
                        return;
                    case 1:
                        int i3 = UserInfoModifyActivity.f٦٦٢٩;
                        context.m٦٢٦١(true);
                        return;
                    case 2:
                        int i4 = UserInfoModifyActivity.f٦٦٢٩;
                        context.m٦٢٦٢();
                        Intrinsics.checkNotNullParameter(context, "fragmentActivity");
                        context.startActivityForResult(new Intent(context, SelectCountryActivity.class), 10001);
                        return;
                    case 3:
                        int i5 = UserInfoModifyActivity.f٦٦٢٩;
                        context.m٦٢٦٢();
                        Intrinsics.checkNotNullParameter(context, "fragmentActivity");
                        context.startActivityForResult(new Intent(context, SelectCountryActivity.class), 10001);
                        return;
                    case 4:
                        int i6 = UserInfoModifyActivity.f٦٦٢٩;
                        context.m٦٢٦٢();
                        context.m٦٢٦٤();
                        return;
                    case 5:
                        int i7 = UserInfoModifyActivity.f٦٦٢٩;
                        context.m٦٢٦٢();
                        context.m٦٢٦٤();
                        return;
                    case 6:
                        ActivityUserInfoModifyBinding activityUserInfoModifyBinding4 = context.f٦٦٣٥;
                        Unit unit = null;
                        if (activityUserInfoModifyBinding4 == null) {
                            Intrinsics.थछबॼ("_binding");
                            throw null;
                        }
                        context.hideIME(activityUserInfoModifyBinding4.tvNick);
                        ActivityUserInfoModifyBinding activityUserInfoModifyBinding5 = context.f٦٦٣٥;
                        if (activityUserInfoModifyBinding5 == null) {
                            Intrinsics.थछबॼ("_binding");
                            throw null;
                        }
                        String strReplaceAll = context.f٦٦٣٣.matcher(String.valueOf(activityUserInfoModifyBinding5.tvNick.m١٦٨getText())).replaceAll("");
                        Intrinsics.checkNotNullExpressionValue(strReplaceAll, "replaceAll(...)");
                        UserInfo userInfo = context.f٦٦٣٨;
                        if (strReplaceAll.equals(userInfo != null ? userInfo.getNick() : null)) {
                            C١٣٠٧.m٣٥٤١(context.getString(R.string.room_setting_no_change), new Object[0]);
                            return;
                        }
                        if ((strReplaceAll.length() > 0 ? strReplaceAll : null) != null) {
                            UserInfo userInfo2 = new UserInfo();
                            userInfo2.setUid(((IAuthCore) CoreManager.getCore(IAuthCore.class)).getCurrentUid());
                            userInfo2.setNick(strReplaceAll);
                            IUserCore core2 = CoreManager.getCore(IUserCore.class);
                            if (core2 != null) {
                                core2.requestUpdateUserInfo(userInfo2);
                                unit = Unit.ओथऱछ;
                            }
                            if (unit != null) {
                                return;
                            }
                        }
                        C١٣٠٧.m٣٥٤١(context.getString(R.string.input_content_empty), new Object[0]);
                        return;
                    case 7:
                        int i8 = UserInfoModifyActivity.f٦٦٢٩;
                        context.m٦٢٦٢();
                        Intrinsics.checkNotNullParameter(context, "context");
                        context.startActivityForResult(new Intent(context, ModifyUserInfoActivity.class), 4);
                        return;
                    default:
                        int i9 = UserInfoModifyActivity.f٦٦٢٩;
                        context.m٦٢٦٢();
                        VipGradeInfo vipGradeInfo = context.f٦٦٣٢;
                        if (vipGradeInfo != null) {
                            C٣٤٨١ r1 = new C٣٤٨١(vipGradeInfo, 3);
                            r1.f١٢٧١٨ = context;
                            context.showDialogFragment(r1);
                            return;
                        }
                        return;
                }
            }
        });
        ActivityUserInfoModifyBinding activityUserInfoModifyBinding4 = this.f٦٦٣٥;
        if (activityUserInfoModifyBinding4 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        final int i2 = 1;
        activityUserInfoModifyBinding4.civAvatar.setOnClickListener(new View.OnClickListener(this) { // from class: com.dika.mobile.ui.me.user.activity.छबऩआ

            public final /* synthetic */ UserInfoModifyActivity f٦٦٧٤;

            {
                this.f٦٦٧٤ = this;
            }

            public final void onClick(View view) throws IllegalStateException, IllegalArgumentException {
                Context context = this.f٦٦٧٤;
                switch (i2) {
                    case 0:
                        int i3 = UserInfoModifyActivity.f٦٦٢٩;
                        context.m٦٢٦٢();
                        return;
                    case 1:
                        int i4 = UserInfoModifyActivity.f٦٦٢٩;
                        context.m٦٢٦١(true);
                        return;
                    case 2:
                        int i5 = UserInfoModifyActivity.f٦٦٢٩;
                        context.m٦٢٦٢();
                        Intrinsics.checkNotNullParameter(context, "fragmentActivity");
                        context.startActivityForResult(new Intent(context, SelectCountryActivity.class), 10001);
                        return;
                    case 3:
                        int i6 = UserInfoModifyActivity.f٦٦٢٩;
                        context.m٦٢٦٢();
                        Intrinsics.checkNotNullParameter(context, "fragmentActivity");
                        context.startActivityForResult(new Intent(context, SelectCountryActivity.class), 10001);
                        return;
                    case 4:
                        int i7 = UserInfoModifyActivity.f٦٦٢٩;
                        context.m٦٢٦٢();
                        context.m٦٢٦٤();
                        return;
                    case 5:
                        int i8 = UserInfoModifyActivity.f٦٦٢٩;
                        context.m٦٢٦٢();
                        context.m٦٢٦٤();
                        return;
                    case 6:
                        ActivityUserInfoModifyBinding activityUserInfoModifyBinding5 = context.f٦٦٣٥;
                        Unit unit = null;
                        if (activityUserInfoModifyBinding5 == null) {
                            Intrinsics.थछबॼ("_binding");
                            throw null;
                        }
                        context.hideIME(activityUserInfoModifyBinding5.tvNick);
                        ActivityUserInfoModifyBinding activityUserInfoModifyBinding6 = context.f٦٦٣٥;
                        if (activityUserInfoModifyBinding6 == null) {
                            Intrinsics.थछबॼ("_binding");
                            throw null;
                        }
                        String strReplaceAll = context.f٦٦٣٣.matcher(String.valueOf(activityUserInfoModifyBinding6.tvNick.m١٦٨getText())).replaceAll("");
                        Intrinsics.checkNotNullExpressionValue(strReplaceAll, "replaceAll(...)");
                        UserInfo userInfo = context.f٦٦٣٨;
                        if (strReplaceAll.equals(userInfo != null ? userInfo.getNick() : null)) {
                            C١٣٠٧.m٣٥٤١(context.getString(R.string.room_setting_no_change), new Object[0]);
                            return;
                        }
                        if ((strReplaceAll.length() > 0 ? strReplaceAll : null) != null) {
                            UserInfo userInfo2 = new UserInfo();
                            userInfo2.setUid(((IAuthCore) CoreManager.getCore(IAuthCore.class)).getCurrentUid());
                            userInfo2.setNick(strReplaceAll);
                            IUserCore core2 = CoreManager.getCore(IUserCore.class);
                            if (core2 != null) {
                                core2.requestUpdateUserInfo(userInfo2);
                                unit = Unit.ओथऱछ;
                            }
                            if (unit != null) {
                                return;
                            }
                        }
                        C١٣٠٧.m٣٥٤١(context.getString(R.string.input_content_empty), new Object[0]);
                        return;
                    case 7:
                        int i9 = UserInfoModifyActivity.f٦٦٢٩;
                        context.m٦٢٦٢();
                        Intrinsics.checkNotNullParameter(context, "context");
                        context.startActivityForResult(new Intent(context, ModifyUserInfoActivity.class), 4);
                        return;
                    default:
                        int i10 = UserInfoModifyActivity.f٦٦٢٩;
                        context.m٦٢٦٢();
                        VipGradeInfo vipGradeInfo = context.f٦٦٣٢;
                        if (vipGradeInfo != null) {
                            C٣٤٨١ r1 = new C٣٤٨١(vipGradeInfo, 3);
                            r1.f١٢٧١٨ = context;
                            context.showDialogFragment(r1);
                            return;
                        }
                        return;
                }
            }
        });
        ActivityUserInfoModifyBinding activityUserInfoModifyBinding5 = this.f٦٦٣٥;
        if (activityUserInfoModifyBinding5 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        final int i3 = 2;
        activityUserInfoModifyBinding5.countryTextView.setOnClickListener(new View.OnClickListener(this) { // from class: com.dika.mobile.ui.me.user.activity.छबऩआ

            public final /* synthetic */ UserInfoModifyActivity f٦٦٧٤;

            {
                this.f٦٦٧٤ = this;
            }

            public final void onClick(View view) throws IllegalStateException, IllegalArgumentException {
                Context context = this.f٦٦٧٤;
                switch (i3) {
                    case 0:
                        int i4 = UserInfoModifyActivity.f٦٦٢٩;
                        context.m٦٢٦٢();
                        return;
                    case 1:
                        int i5 = UserInfoModifyActivity.f٦٦٢٩;
                        context.m٦٢٦١(true);
                        return;
                    case 2:
                        int i6 = UserInfoModifyActivity.f٦٦٢٩;
                        context.m٦٢٦٢();
                        Intrinsics.checkNotNullParameter(context, "fragmentActivity");
                        context.startActivityForResult(new Intent(context, SelectCountryActivity.class), 10001);
                        return;
                    case 3:
                        int i7 = UserInfoModifyActivity.f٦٦٢٩;
                        context.m٦٢٦٢();
                        Intrinsics.checkNotNullParameter(context, "fragmentActivity");
                        context.startActivityForResult(new Intent(context, SelectCountryActivity.class), 10001);
                        return;
                    case 4:
                        int i8 = UserInfoModifyActivity.f٦٦٢٩;
                        context.m٦٢٦٢();
                        context.m٦٢٦٤();
                        return;
                    case 5:
                        int i9 = UserInfoModifyActivity.f٦٦٢٩;
                        context.m٦٢٦٢();
                        context.m٦٢٦٤();
                        return;
                    case 6:
                        ActivityUserInfoModifyBinding activityUserInfoModifyBinding6 = context.f٦٦٣٥;
                        Unit unit = null;
                        if (activityUserInfoModifyBinding6 == null) {
                            Intrinsics.थछबॼ("_binding");
                            throw null;
                        }
                        context.hideIME(activityUserInfoModifyBinding6.tvNick);
                        ActivityUserInfoModifyBinding activityUserInfoModifyBinding7 = context.f٦٦٣٥;
                        if (activityUserInfoModifyBinding7 == null) {
                            Intrinsics.थछबॼ("_binding");
                            throw null;
                        }
                        String strReplaceAll = context.f٦٦٣٣.matcher(String.valueOf(activityUserInfoModifyBinding7.tvNick.m١٦٨getText())).replaceAll("");
                        Intrinsics.checkNotNullExpressionValue(strReplaceAll, "replaceAll(...)");
                        UserInfo userInfo = context.f٦٦٣٨;
                        if (strReplaceAll.equals(userInfo != null ? userInfo.getNick() : null)) {
                            C١٣٠٧.m٣٥٤١(context.getString(R.string.room_setting_no_change), new Object[0]);
                            return;
                        }
                        if ((strReplaceAll.length() > 0 ? strReplaceAll : null) != null) {
                            UserInfo userInfo2 = new UserInfo();
                            userInfo2.setUid(((IAuthCore) CoreManager.getCore(IAuthCore.class)).getCurrentUid());
                            userInfo2.setNick(strReplaceAll);
                            IUserCore core2 = CoreManager.getCore(IUserCore.class);
                            if (core2 != null) {
                                core2.requestUpdateUserInfo(userInfo2);
                                unit = Unit.ओथऱछ;
                            }
                            if (unit != null) {
                                return;
                            }
                        }
                        C١٣٠٧.m٣٥٤١(context.getString(R.string.input_content_empty), new Object[0]);
                        return;
                    case 7:
                        int i10 = UserInfoModifyActivity.f٦٦٢٩;
                        context.m٦٢٦٢();
                        Intrinsics.checkNotNullParameter(context, "context");
                        context.startActivityForResult(new Intent(context, ModifyUserInfoActivity.class), 4);
                        return;
                    default:
                        int i11 = UserInfoModifyActivity.f٦٦٢٩;
                        context.m٦٢٦٢();
                        VipGradeInfo vipGradeInfo = context.f٦٦٣٢;
                        if (vipGradeInfo != null) {
                            C٣٤٨١ r1 = new C٣٤٨١(vipGradeInfo, 3);
                            r1.f١٢٧١٨ = context;
                            context.showDialogFragment(r1);
                            return;
                        }
                        return;
                }
            }
        });
        ActivityUserInfoModifyBinding activityUserInfoModifyBinding6 = this.f٦٦٣٥;
        if (activityUserInfoModifyBinding6 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        final int i4 = 3;
        activityUserInfoModifyBinding6.tvCountry.setOnClickListener(new View.OnClickListener(this) { // from class: com.dika.mobile.ui.me.user.activity.छबऩआ

            public final /* synthetic */ UserInfoModifyActivity f٦٦٧٤;

            {
                this.f٦٦٧٤ = this;
            }

            public final void onClick(View view) throws IllegalStateException, IllegalArgumentException {
                Context context = this.f٦٦٧٤;
                switch (i4) {
                    case 0:
                        int i5 = UserInfoModifyActivity.f٦٦٢٩;
                        context.m٦٢٦٢();
                        return;
                    case 1:
                        int i6 = UserInfoModifyActivity.f٦٦٢٩;
                        context.m٦٢٦١(true);
                        return;
                    case 2:
                        int i7 = UserInfoModifyActivity.f٦٦٢٩;
                        context.m٦٢٦٢();
                        Intrinsics.checkNotNullParameter(context, "fragmentActivity");
                        context.startActivityForResult(new Intent(context, SelectCountryActivity.class), 10001);
                        return;
                    case 3:
                        int i8 = UserInfoModifyActivity.f٦٦٢٩;
                        context.m٦٢٦٢();
                        Intrinsics.checkNotNullParameter(context, "fragmentActivity");
                        context.startActivityForResult(new Intent(context, SelectCountryActivity.class), 10001);
                        return;
                    case 4:
                        int i9 = UserInfoModifyActivity.f٦٦٢٩;
                        context.m٦٢٦٢();
                        context.m٦٢٦٤();
                        return;
                    case 5:
                        int i10 = UserInfoModifyActivity.f٦٦٢٩;
                        context.m٦٢٦٢();
                        context.m٦٢٦٤();
                        return;
                    case 6:
                        ActivityUserInfoModifyBinding activityUserInfoModifyBinding7 = context.f٦٦٣٥;
                        Unit unit = null;
                        if (activityUserInfoModifyBinding7 == null) {
                            Intrinsics.थछबॼ("_binding");
                            throw null;
                        }
                        context.hideIME(activityUserInfoModifyBinding7.tvNick);
                        ActivityUserInfoModifyBinding activityUserInfoModifyBinding8 = context.f٦٦٣٥;
                        if (activityUserInfoModifyBinding8 == null) {
                            Intrinsics.थछबॼ("_binding");
                            throw null;
                        }
                        String strReplaceAll = context.f٦٦٣٣.matcher(String.valueOf(activityUserInfoModifyBinding8.tvNick.m١٦٨getText())).replaceAll("");
                        Intrinsics.checkNotNullExpressionValue(strReplaceAll, "replaceAll(...)");
                        UserInfo userInfo = context.f٦٦٣٨;
                        if (strReplaceAll.equals(userInfo != null ? userInfo.getNick() : null)) {
                            C١٣٠٧.m٣٥٤١(context.getString(R.string.room_setting_no_change), new Object[0]);
                            return;
                        }
                        if ((strReplaceAll.length() > 0 ? strReplaceAll : null) != null) {
                            UserInfo userInfo2 = new UserInfo();
                            userInfo2.setUid(((IAuthCore) CoreManager.getCore(IAuthCore.class)).getCurrentUid());
                            userInfo2.setNick(strReplaceAll);
                            IUserCore core2 = CoreManager.getCore(IUserCore.class);
                            if (core2 != null) {
                                core2.requestUpdateUserInfo(userInfo2);
                                unit = Unit.ओथऱछ;
                            }
                            if (unit != null) {
                                return;
                            }
                        }
                        C١٣٠٧.m٣٥٤١(context.getString(R.string.input_content_empty), new Object[0]);
                        return;
                    case 7:
                        int i11 = UserInfoModifyActivity.f٦٦٢٩;
                        context.m٦٢٦٢();
                        Intrinsics.checkNotNullParameter(context, "context");
                        context.startActivityForResult(new Intent(context, ModifyUserInfoActivity.class), 4);
                        return;
                    default:
                        int i12 = UserInfoModifyActivity.f٦٦٢٩;
                        context.m٦٢٦٢();
                        VipGradeInfo vipGradeInfo = context.f٦٦٣٢;
                        if (vipGradeInfo != null) {
                            C٣٤٨١ r1 = new C٣٤٨١(vipGradeInfo, 3);
                            r1.f١٢٧١٨ = context;
                            context.showDialogFragment(r1);
                            return;
                        }
                        return;
                }
            }
        });
        ActivityUserInfoModifyBinding activityUserInfoModifyBinding7 = this.f٦٦٣٥;
        if (activityUserInfoModifyBinding7 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        final int i5 = 4;
        activityUserInfoModifyBinding7.birthTextView.setOnClickListener(new View.OnClickListener(this) { // from class: com.dika.mobile.ui.me.user.activity.छबऩआ

            public final /* synthetic */ UserInfoModifyActivity f٦٦٧٤;

            {
                this.f٦٦٧٤ = this;
            }

            public final void onClick(View view) throws IllegalStateException, IllegalArgumentException {
                Context context = this.f٦٦٧٤;
                switch (i5) {
                    case 0:
                        int i6 = UserInfoModifyActivity.f٦٦٢٩;
                        context.m٦٢٦٢();
                        return;
                    case 1:
                        int i7 = UserInfoModifyActivity.f٦٦٢٩;
                        context.m٦٢٦١(true);
                        return;
                    case 2:
                        int i8 = UserInfoModifyActivity.f٦٦٢٩;
                        context.m٦٢٦٢();
                        Intrinsics.checkNotNullParameter(context, "fragmentActivity");
                        context.startActivityForResult(new Intent(context, SelectCountryActivity.class), 10001);
                        return;
                    case 3:
                        int i9 = UserInfoModifyActivity.f٦٦٢٩;
                        context.m٦٢٦٢();
                        Intrinsics.checkNotNullParameter(context, "fragmentActivity");
                        context.startActivityForResult(new Intent(context, SelectCountryActivity.class), 10001);
                        return;
                    case 4:
                        int i10 = UserInfoModifyActivity.f٦٦٢٩;
                        context.m٦٢٦٢();
                        context.m٦٢٦٤();
                        return;
                    case 5:
                        int i11 = UserInfoModifyActivity.f٦٦٢٩;
                        context.m٦٢٦٢();
                        context.m٦٢٦٤();
                        return;
                    case 6:
                        ActivityUserInfoModifyBinding activityUserInfoModifyBinding8 = context.f٦٦٣٥;
                        Unit unit = null;
                        if (activityUserInfoModifyBinding8 == null) {
                            Intrinsics.थछबॼ("_binding");
                            throw null;
                        }
                        context.hideIME(activityUserInfoModifyBinding8.tvNick);
                        ActivityUserInfoModifyBinding activityUserInfoModifyBinding9 = context.f٦٦٣٥;
                        if (activityUserInfoModifyBinding9 == null) {
                            Intrinsics.थछबॼ("_binding");
                            throw null;
                        }
                        String strReplaceAll = context.f٦٦٣٣.matcher(String.valueOf(activityUserInfoModifyBinding9.tvNick.m١٦٨getText())).replaceAll("");
                        Intrinsics.checkNotNullExpressionValue(strReplaceAll, "replaceAll(...)");
                        UserInfo userInfo = context.f٦٦٣٨;
                        if (strReplaceAll.equals(userInfo != null ? userInfo.getNick() : null)) {
                            C١٣٠٧.m٣٥٤١(context.getString(R.string.room_setting_no_change), new Object[0]);
                            return;
                        }
                        if ((strReplaceAll.length() > 0 ? strReplaceAll : null) != null) {
                            UserInfo userInfo2 = new UserInfo();
                            userInfo2.setUid(((IAuthCore) CoreManager.getCore(IAuthCore.class)).getCurrentUid());
                            userInfo2.setNick(strReplaceAll);
                            IUserCore core2 = CoreManager.getCore(IUserCore.class);
                            if (core2 != null) {
                                core2.requestUpdateUserInfo(userInfo2);
                                unit = Unit.ओथऱछ;
                            }
                            if (unit != null) {
                                return;
                            }
                        }
                        C١٣٠٧.m٣٥٤١(context.getString(R.string.input_content_empty), new Object[0]);
                        return;
                    case 7:
                        int i12 = UserInfoModifyActivity.f٦٦٢٩;
                        context.m٦٢٦٢();
                        Intrinsics.checkNotNullParameter(context, "context");
                        context.startActivityForResult(new Intent(context, ModifyUserInfoActivity.class), 4);
                        return;
                    default:
                        int i13 = UserInfoModifyActivity.f٦٦٢٩;
                        context.m٦٢٦٢();
                        VipGradeInfo vipGradeInfo = context.f٦٦٣٢;
                        if (vipGradeInfo != null) {
                            C٣٤٨١ r1 = new C٣٤٨١(vipGradeInfo, 3);
                            r1.f١٢٧١٨ = context;
                            context.showDialogFragment(r1);
                            return;
                        }
                        return;
                }
            }
        });
        ActivityUserInfoModifyBinding activityUserInfoModifyBinding8 = this.f٦٦٣٥;
        if (activityUserInfoModifyBinding8 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        final int i6 = 5;
        activityUserInfoModifyBinding8.tvBirth.setOnClickListener(new View.OnClickListener(this) { // from class: com.dika.mobile.ui.me.user.activity.छबऩआ

            public final /* synthetic */ UserInfoModifyActivity f٦٦٧٤;

            {
                this.f٦٦٧٤ = this;
            }

            public final void onClick(View view) throws IllegalStateException, IllegalArgumentException {
                Context context = this.f٦٦٧٤;
                switch (i6) {
                    case 0:
                        int i7 = UserInfoModifyActivity.f٦٦٢٩;
                        context.m٦٢٦٢();
                        return;
                    case 1:
                        int i8 = UserInfoModifyActivity.f٦٦٢٩;
                        context.m٦٢٦١(true);
                        return;
                    case 2:
                        int i9 = UserInfoModifyActivity.f٦٦٢٩;
                        context.m٦٢٦٢();
                        Intrinsics.checkNotNullParameter(context, "fragmentActivity");
                        context.startActivityForResult(new Intent(context, SelectCountryActivity.class), 10001);
                        return;
                    case 3:
                        int i10 = UserInfoModifyActivity.f٦٦٢٩;
                        context.m٦٢٦٢();
                        Intrinsics.checkNotNullParameter(context, "fragmentActivity");
                        context.startActivityForResult(new Intent(context, SelectCountryActivity.class), 10001);
                        return;
                    case 4:
                        int i11 = UserInfoModifyActivity.f٦٦٢٩;
                        context.m٦٢٦٢();
                        context.m٦٢٦٤();
                        return;
                    case 5:
                        int i12 = UserInfoModifyActivity.f٦٦٢٩;
                        context.m٦٢٦٢();
                        context.m٦٢٦٤();
                        return;
                    case 6:
                        ActivityUserInfoModifyBinding activityUserInfoModifyBinding9 = context.f٦٦٣٥;
                        Unit unit = null;
                        if (activityUserInfoModifyBinding9 == null) {
                            Intrinsics.थछबॼ("_binding");
                            throw null;
                        }
                        context.hideIME(activityUserInfoModifyBinding9.tvNick);
                        ActivityUserInfoModifyBinding activityUserInfoModifyBinding10 = context.f٦٦٣٥;
                        if (activityUserInfoModifyBinding10 == null) {
                            Intrinsics.थछबॼ("_binding");
                            throw null;
                        }
                        String strReplaceAll = context.f٦٦٣٣.matcher(String.valueOf(activityUserInfoModifyBinding10.tvNick.m١٦٨getText())).replaceAll("");
                        Intrinsics.checkNotNullExpressionValue(strReplaceAll, "replaceAll(...)");
                        UserInfo userInfo = context.f٦٦٣٨;
                        if (strReplaceAll.equals(userInfo != null ? userInfo.getNick() : null)) {
                            C١٣٠٧.m٣٥٤١(context.getString(R.string.room_setting_no_change), new Object[0]);
                            return;
                        }
                        if ((strReplaceAll.length() > 0 ? strReplaceAll : null) != null) {
                            UserInfo userInfo2 = new UserInfo();
                            userInfo2.setUid(((IAuthCore) CoreManager.getCore(IAuthCore.class)).getCurrentUid());
                            userInfo2.setNick(strReplaceAll);
                            IUserCore core2 = CoreManager.getCore(IUserCore.class);
                            if (core2 != null) {
                                core2.requestUpdateUserInfo(userInfo2);
                                unit = Unit.ओथऱछ;
                            }
                            if (unit != null) {
                                return;
                            }
                        }
                        C١٣٠٧.m٣٥٤١(context.getString(R.string.input_content_empty), new Object[0]);
                        return;
                    case 7:
                        int i13 = UserInfoModifyActivity.f٦٦٢٩;
                        context.m٦٢٦٢();
                        Intrinsics.checkNotNullParameter(context, "context");
                        context.startActivityForResult(new Intent(context, ModifyUserInfoActivity.class), 4);
                        return;
                    default:
                        int i14 = UserInfoModifyActivity.f٦٦٢٩;
                        context.m٦٢٦٢();
                        VipGradeInfo vipGradeInfo = context.f٦٦٣٢;
                        if (vipGradeInfo != null) {
                            C٣٤٨١ r1 = new C٣٤٨١(vipGradeInfo, 3);
                            r1.f١٢٧١٨ = context;
                            context.showDialogFragment(r1);
                            return;
                        }
                        return;
                }
            }
        });
        ActivityUserInfoModifyBinding activityUserInfoModifyBinding9 = this.f٦٦٣٥;
        if (activityUserInfoModifyBinding9 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        final int i7 = 6;
        activityUserInfoModifyBinding9.btnSaveNick.setOnClickListener(new View.OnClickListener(this) { // from class: com.dika.mobile.ui.me.user.activity.छबऩआ

            public final /* synthetic */ UserInfoModifyActivity f٦٦٧٤;

            {
                this.f٦٦٧٤ = this;
            }

            public final void onClick(View view) throws IllegalStateException, IllegalArgumentException {
                Context context = this.f٦٦٧٤;
                switch (i7) {
                    case 0:
                        int i8 = UserInfoModifyActivity.f٦٦٢٩;
                        context.m٦٢٦٢();
                        return;
                    case 1:
                        int i9 = UserInfoModifyActivity.f٦٦٢٩;
                        context.m٦٢٦١(true);
                        return;
                    case 2:
                        int i10 = UserInfoModifyActivity.f٦٦٢٩;
                        context.m٦٢٦٢();
                        Intrinsics.checkNotNullParameter(context, "fragmentActivity");
                        context.startActivityForResult(new Intent(context, SelectCountryActivity.class), 10001);
                        return;
                    case 3:
                        int i11 = UserInfoModifyActivity.f٦٦٢٩;
                        context.m٦٢٦٢();
                        Intrinsics.checkNotNullParameter(context, "fragmentActivity");
                        context.startActivityForResult(new Intent(context, SelectCountryActivity.class), 10001);
                        return;
                    case 4:
                        int i12 = UserInfoModifyActivity.f٦٦٢٩;
                        context.m٦٢٦٢();
                        context.m٦٢٦٤();
                        return;
                    case 5:
                        int i13 = UserInfoModifyActivity.f٦٦٢٩;
                        context.m٦٢٦٢();
                        context.m٦٢٦٤();
                        return;
                    case 6:
                        ActivityUserInfoModifyBinding activityUserInfoModifyBinding10 = context.f٦٦٣٥;
                        Unit unit = null;
                        if (activityUserInfoModifyBinding10 == null) {
                            Intrinsics.थछबॼ("_binding");
                            throw null;
                        }
                        context.hideIME(activityUserInfoModifyBinding10.tvNick);
                        ActivityUserInfoModifyBinding activityUserInfoModifyBinding11 = context.f٦٦٣٥;
                        if (activityUserInfoModifyBinding11 == null) {
                            Intrinsics.थछबॼ("_binding");
                            throw null;
                        }
                        String strReplaceAll = context.f٦٦٣٣.matcher(String.valueOf(activityUserInfoModifyBinding11.tvNick.m١٦٨getText())).replaceAll("");
                        Intrinsics.checkNotNullExpressionValue(strReplaceAll, "replaceAll(...)");
                        UserInfo userInfo = context.f٦٦٣٨;
                        if (strReplaceAll.equals(userInfo != null ? userInfo.getNick() : null)) {
                            C١٣٠٧.m٣٥٤١(context.getString(R.string.room_setting_no_change), new Object[0]);
                            return;
                        }
                        if ((strReplaceAll.length() > 0 ? strReplaceAll : null) != null) {
                            UserInfo userInfo2 = new UserInfo();
                            userInfo2.setUid(((IAuthCore) CoreManager.getCore(IAuthCore.class)).getCurrentUid());
                            userInfo2.setNick(strReplaceAll);
                            IUserCore core2 = CoreManager.getCore(IUserCore.class);
                            if (core2 != null) {
                                core2.requestUpdateUserInfo(userInfo2);
                                unit = Unit.ओथऱछ;
                            }
                            if (unit != null) {
                                return;
                            }
                        }
                        C١٣٠٧.m٣٥٤١(context.getString(R.string.input_content_empty), new Object[0]);
                        return;
                    case 7:
                        int i14 = UserInfoModifyActivity.f٦٦٢٩;
                        context.m٦٢٦٢();
                        Intrinsics.checkNotNullParameter(context, "context");
                        context.startActivityForResult(new Intent(context, ModifyUserInfoActivity.class), 4);
                        return;
                    default:
                        int i15 = UserInfoModifyActivity.f٦٦٢٩;
                        context.m٦٢٦٢();
                        VipGradeInfo vipGradeInfo = context.f٦٦٣٢;
                        if (vipGradeInfo != null) {
                            C٣٤٨١ r1 = new C٣٤٨١(vipGradeInfo, 3);
                            r1.f١٢٧١٨ = context;
                            context.showDialogFragment(r1);
                            return;
                        }
                        return;
                }
            }
        });
        ActivityUserInfoModifyBinding activityUserInfoModifyBinding10 = this.f٦٦٣٥;
        if (activityUserInfoModifyBinding10 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        final int i8 = 7;
        activityUserInfoModifyBinding10.gSignature.setOnClickListener(new View.OnClickListener(this) { // from class: com.dika.mobile.ui.me.user.activity.छबऩआ

            public final /* synthetic */ UserInfoModifyActivity f٦٦٧٤;

            {
                this.f٦٦٧٤ = this;
            }

            public final void onClick(View view) throws IllegalStateException, IllegalArgumentException {
                Context context = this.f٦٦٧٤;
                switch (i8) {
                    case 0:
                        int i9 = UserInfoModifyActivity.f٦٦٢٩;
                        context.m٦٢٦٢();
                        return;
                    case 1:
                        int i10 = UserInfoModifyActivity.f٦٦٢٩;
                        context.m٦٢٦١(true);
                        return;
                    case 2:
                        int i11 = UserInfoModifyActivity.f٦٦٢٩;
                        context.m٦٢٦٢();
                        Intrinsics.checkNotNullParameter(context, "fragmentActivity");
                        context.startActivityForResult(new Intent(context, SelectCountryActivity.class), 10001);
                        return;
                    case 3:
                        int i12 = UserInfoModifyActivity.f٦٦٢٩;
                        context.m٦٢٦٢();
                        Intrinsics.checkNotNullParameter(context, "fragmentActivity");
                        context.startActivityForResult(new Intent(context, SelectCountryActivity.class), 10001);
                        return;
                    case 4:
                        int i13 = UserInfoModifyActivity.f٦٦٢٩;
                        context.m٦٢٦٢();
                        context.m٦٢٦٤();
                        return;
                    case 5:
                        int i14 = UserInfoModifyActivity.f٦٦٢٩;
                        context.m٦٢٦٢();
                        context.m٦٢٦٤();
                        return;
                    case 6:
                        ActivityUserInfoModifyBinding activityUserInfoModifyBinding11 = context.f٦٦٣٥;
                        Unit unit = null;
                        if (activityUserInfoModifyBinding11 == null) {
                            Intrinsics.थछबॼ("_binding");
                            throw null;
                        }
                        context.hideIME(activityUserInfoModifyBinding11.tvNick);
                        ActivityUserInfoModifyBinding activityUserInfoModifyBinding12 = context.f٦٦٣٥;
                        if (activityUserInfoModifyBinding12 == null) {
                            Intrinsics.थछबॼ("_binding");
                            throw null;
                        }
                        String strReplaceAll = context.f٦٦٣٣.matcher(String.valueOf(activityUserInfoModifyBinding12.tvNick.m١٦٨getText())).replaceAll("");
                        Intrinsics.checkNotNullExpressionValue(strReplaceAll, "replaceAll(...)");
                        UserInfo userInfo = context.f٦٦٣٨;
                        if (strReplaceAll.equals(userInfo != null ? userInfo.getNick() : null)) {
                            C١٣٠٧.m٣٥٤١(context.getString(R.string.room_setting_no_change), new Object[0]);
                            return;
                        }
                        if ((strReplaceAll.length() > 0 ? strReplaceAll : null) != null) {
                            UserInfo userInfo2 = new UserInfo();
                            userInfo2.setUid(((IAuthCore) CoreManager.getCore(IAuthCore.class)).getCurrentUid());
                            userInfo2.setNick(strReplaceAll);
                            IUserCore core2 = CoreManager.getCore(IUserCore.class);
                            if (core2 != null) {
                                core2.requestUpdateUserInfo(userInfo2);
                                unit = Unit.ओथऱछ;
                            }
                            if (unit != null) {
                                return;
                            }
                        }
                        C١٣٠٧.m٣٥٤١(context.getString(R.string.input_content_empty), new Object[0]);
                        return;
                    case 7:
                        int i15 = UserInfoModifyActivity.f٦٦٢٩;
                        context.m٦٢٦٢();
                        Intrinsics.checkNotNullParameter(context, "context");
                        context.startActivityForResult(new Intent(context, ModifyUserInfoActivity.class), 4);
                        return;
                    default:
                        int i16 = UserInfoModifyActivity.f٦٦٢٩;
                        context.m٦٢٦٢();
                        VipGradeInfo vipGradeInfo = context.f٦٦٣٢;
                        if (vipGradeInfo != null) {
                            C٣٤٨١ r1 = new C٣٤٨١(vipGradeInfo, 3);
                            r1.f١٢٧١٨ = context;
                            context.showDialogFragment(r1);
                            return;
                        }
                        return;
                }
            }
        });
        ActivityUserInfoModifyBinding activityUserInfoModifyBinding11 = this.f٦٦٣٥;
        if (activityUserInfoModifyBinding11 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        activityUserInfoModifyBinding11.rvPhotos.m٦٣٦٨(this);
        ActivityUserInfoModifyBinding activityUserInfoModifyBinding12 = this.f٦٦٣٥;
        if (activityUserInfoModifyBinding12 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        activityUserInfoModifyBinding12.followSb.setOnCheckedChangeListener(new C١٦٥٨(this, 0));
        ActivityUserInfoModifyBinding activityUserInfoModifyBinding13 = this.f٦٦٣٥;
        if (activityUserInfoModifyBinding13 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        final int i9 = 8;
        activityUserInfoModifyBinding13.followBtnFrame.setOnClickListener(new View.OnClickListener(this) { // from class: com.dika.mobile.ui.me.user.activity.छबऩआ

            public final /* synthetic */ UserInfoModifyActivity f٦٦٧٤;

            {
                this.f٦٦٧٤ = this;
            }

            public final void onClick(View view) throws IllegalStateException, IllegalArgumentException {
                Context context = this.f٦٦٧٤;
                switch (i9) {
                    case 0:
                        int i10 = UserInfoModifyActivity.f٦٦٢٩;
                        context.m٦٢٦٢();
                        return;
                    case 1:
                        int i11 = UserInfoModifyActivity.f٦٦٢٩;
                        context.m٦٢٦١(true);
                        return;
                    case 2:
                        int i12 = UserInfoModifyActivity.f٦٦٢٩;
                        context.m٦٢٦٢();
                        Intrinsics.checkNotNullParameter(context, "fragmentActivity");
                        context.startActivityForResult(new Intent(context, SelectCountryActivity.class), 10001);
                        return;
                    case 3:
                        int i13 = UserInfoModifyActivity.f٦٦٢٩;
                        context.m٦٢٦٢();
                        Intrinsics.checkNotNullParameter(context, "fragmentActivity");
                        context.startActivityForResult(new Intent(context, SelectCountryActivity.class), 10001);
                        return;
                    case 4:
                        int i14 = UserInfoModifyActivity.f٦٦٢٩;
                        context.m٦٢٦٢();
                        context.m٦٢٦٤();
                        return;
                    case 5:
                        int i15 = UserInfoModifyActivity.f٦٦٢٩;
                        context.m٦٢٦٢();
                        context.m٦٢٦٤();
                        return;
                    case 6:
                        ActivityUserInfoModifyBinding activityUserInfoModifyBinding14 = context.f٦٦٣٥;
                        Unit unit = null;
                        if (activityUserInfoModifyBinding14 == null) {
                            Intrinsics.थछबॼ("_binding");
                            throw null;
                        }
                        context.hideIME(activityUserInfoModifyBinding14.tvNick);
                        ActivityUserInfoModifyBinding activityUserInfoModifyBinding15 = context.f٦٦٣٥;
                        if (activityUserInfoModifyBinding15 == null) {
                            Intrinsics.थछबॼ("_binding");
                            throw null;
                        }
                        String strReplaceAll = context.f٦٦٣٣.matcher(String.valueOf(activityUserInfoModifyBinding15.tvNick.m١٦٨getText())).replaceAll("");
                        Intrinsics.checkNotNullExpressionValue(strReplaceAll, "replaceAll(...)");
                        UserInfo userInfo = context.f٦٦٣٨;
                        if (strReplaceAll.equals(userInfo != null ? userInfo.getNick() : null)) {
                            C١٣٠٧.m٣٥٤١(context.getString(R.string.room_setting_no_change), new Object[0]);
                            return;
                        }
                        if ((strReplaceAll.length() > 0 ? strReplaceAll : null) != null) {
                            UserInfo userInfo2 = new UserInfo();
                            userInfo2.setUid(((IAuthCore) CoreManager.getCore(IAuthCore.class)).getCurrentUid());
                            userInfo2.setNick(strReplaceAll);
                            IUserCore core2 = CoreManager.getCore(IUserCore.class);
                            if (core2 != null) {
                                core2.requestUpdateUserInfo(userInfo2);
                                unit = Unit.ओथऱछ;
                            }
                            if (unit != null) {
                                return;
                            }
                        }
                        C١٣٠٧.m٣٥٤١(context.getString(R.string.input_content_empty), new Object[0]);
                        return;
                    case 7:
                        int i16 = UserInfoModifyActivity.f٦٦٢٩;
                        context.m٦٢٦٢();
                        Intrinsics.checkNotNullParameter(context, "context");
                        context.startActivityForResult(new Intent(context, ModifyUserInfoActivity.class), 4);
                        return;
                    default:
                        int i17 = UserInfoModifyActivity.f٦٦٢٩;
                        context.m٦٢٦٢();
                        VipGradeInfo vipGradeInfo = context.f٦٦٣٢;
                        if (vipGradeInfo != null) {
                            C٣٤٨١ r1 = new C٣٤٨١(vipGradeInfo, 3);
                            r1.f١٢٧١٨ = context;
                            context.showDialogFragment(r1);
                            return;
                        }
                        return;
                }
            }
        });
    }

    @CoreEvent(coreClientClass = IUserClient.class)
    public final void onCurrentUserInfoUpdate(UserInfo userInfo) {
        if (userInfo != null) {
            if (userInfo.getUid() != this.f٦٦٣٧) {
                userInfo = null;
            }
            if (userInfo != null) {
                getDialogManager().षग़य़ख();
                this.f٦٦٣٨ = userInfo;
                m٦٢٦٣(userInfo);
            }
        }
    }

    @CoreEvent(coreClientClass = IVipClient.class)
    public final void onGetVipGrade(String str, int i, VipGradeInfo vipGradeInfo) {
        Intrinsics.checkNotNullParameter(str, "tag");
        Intrinsics.checkNotNullParameter(vipGradeInfo, "vipGradeInfo");
        if (Intrinsics.ओथऱछ(str, ((com.tongdaxing.erban.libcommon.base.ओथऱछ) this).TAG)) {
            if (i == 3) {
                this.f٦٦٣٢ = vipGradeInfo;
                m٦٢٦٩();
            } else {
                if (i != 4) {
                    return;
                }
                this.f٦٦٣٠ = vipGradeInfo;
                m٦٢٦٨();
            }
        }
    }

    @CoreEvent(coreClientClass = IPhotoCoreClient.class)
    public final void onPhotoCancel(String str) {
        Intrinsics.checkNotNullParameter(str, "requestTag");
        if (Intrinsics.ओथऱछ(str, this.f٦٦٣٦) || Intrinsics.ओथऱछ(str, this.f٦٦٣٩)) {
            this.f٦٦٣٤ = 0;
            ActivityUserInfoModifyBinding activityUserInfoModifyBinding = this.f٦٦٣٥;
            if (activityUserInfoModifyBinding != null) {
                activityUserInfoModifyBinding.rvPhotos.f٦٨٠٣ = null;
            } else {
                Intrinsics.थछबॼ("_binding");
                throw null;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:52:0x00dc  */
    @CoreEvent(coreClientClass = IPhotoCoreClient.class)
    public final void onPhotoResult(String str, ArrayList<LocalMedia> arrayList) throws IllegalStateException, IllegalArgumentException {
        Unit unit;
        VipDetailInfo vip;
        int i;
        Intrinsics.checkNotNullParameter(str, "requestTag");
        String str2 = this.f٦٦٣٦;
        if (Intrinsics.ओथऱछ(str, str2) || Intrinsics.ओथऱछ(str, this.f٦٦٣٩)) {
            if (arrayList != null && !arrayList.isEmpty()) {
                int vipGrade = 0;
                if (arrayList.get(0) != null) {
                    LocalMedia localMedia = (LocalMedia) arrayList.get(0);
                    if (localMedia != null) {
                        String availablePath = localMedia.getAvailablePath();
                        if (availablePath.equals(localMedia.getPath())) {
                            String realPath = localMedia.getRealPath();
                            availablePath = (realPath == null || realPath.length() == 0) ? localMedia.getPath() : localMedia.getRealPath();
                        }
                        File file = new File(availablePath);
                        if (file.length() > 3145728) {
                            C١٣٠٧.m٣٥٤١(getString(R.string.limit_photo_tip), new Object[0]);
                            return;
                        }
                        if (Intrinsics.ओथऱछ(str, str2) || (i = this.f٦٦٣٤) == 1 || i == 2) {
                            Unit unit2 = null;
                            if (Intrinsics.ओथऱछ(localMedia.getMimeType(), PictureMimeType.ofGIF())) {
                                VipGradeInfo vipGradeInfo = this.f٦٦٣٠;
                                if (vipGradeInfo != null) {
                                    int vipGrade2 = vipGradeInfo.getVipGrade();
                                    UserInfo userInfo = this.f٦٦٣٨;
                                    if (userInfo != null && (vip = userInfo.getVip()) != null) {
                                        vipGrade = vip.getVipGrade();
                                    }
                                    if (vipGrade2 <= vipGrade) { // [ROLE: VIP / CP / Paid]
                                        getDialogManager().अधबह();
                                        IFileCore core = CoreManager.getCore(IFileCore.class);
                                        if (core != null) {
                                            core.upload(file, (String) null, str, 1);
                                            unit2 = Unit.ओथऱछ;
                                        }
                                    } else {
                                        C٣٤٨١ r0 = new C٣٤٨١(this.f٦٦٣٠, 4);
                                        r0.f١٢٧١٨ = this;
                                        showDialogFragment(r0);
                                        unit2 = Unit.ओथऱछ;
                                    }
                                    if (unit2 == null) {
                                        m٦٢٦٦();
                                    }
                                } else {
                                    m٦٢٦٦();
                                }
                                unit = Unit.ओथऱछ;
                            } else {
                                getDialogManager().अधबह();
                                IFileCore core2 = CoreManager.getCore(IFileCore.class);
                                if (core2 != null) {
                                    core2.upload(file, (String) null, str, 1);
                                    unit = Unit.ओथऱछ;
                                } else {
                                    unit = null;
                                }
                            }
                        } else {
                            m٦٢٦٦();
                            unit = Unit.ओथऱछ;
                        }
                        if (unit != null) {
                            return;
                        }
                    }
                    m٦٢٦٦();
                    return;
                }
            }
            m٦٢٦٦();
        }
    }

    @CoreEvent(coreClientClass = IUserClient.class)
    public final void onRequestAddPhoto() {
        toast(getString(R.string.upload_success_wait_review));
        this.f٦٦٣٤ = 0;
        getDialogManager().षग़य़ख();
    }

    @CoreEvent(coreClientClass = IUserClient.class)
    public final void onRequestAddPhotoFaith(String str) {
        Intrinsics.checkNotNullParameter(str, "msg");
        this.f٦٦٣٤ = 0;
        getDialogManager().षग़य़ख();
        toast(str);
    }

    @CoreEvent(coreClientClass = IUserClient.class)
    public final void onRequestDeletePhoto() {
        getDialogManager().षग़य़ख();
    }

    @CoreEvent(coreClientClass = IUserClient.class)
    public final void onRequestDeletePhotoFaith(String str) {
        Intrinsics.checkNotNullParameter(str, "msg");
        toast(getString(R.string.operate_failed_check_net));
        getDialogManager().षग़य़ख();
        toast(str);
    }

    @CoreEvent(coreClientClass = IUserClient.class)
    public final void onRequestReplacePhoto() {
        toast(getString(R.string.upload_success_wait_review));
        this.f٦٦٣٤ = 0;
        getDialogManager().षग़य़ख();
        ActivityUserInfoModifyBinding activityUserInfoModifyBinding = this.f٦٦٣٥;
        if (activityUserInfoModifyBinding != null) {
            activityUserInfoModifyBinding.rvPhotos.f٦٨٠٣ = null;
        } else {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
    }

    @CoreEvent(coreClientClass = IUserClient.class)
    public final void onRequestReplacePhotoFaith(String str) {
        Intrinsics.checkNotNullParameter(str, "msg");
        this.f٦٦٣٤ = 0;
        getDialogManager().षग़य़ख();
        ActivityUserInfoModifyBinding activityUserInfoModifyBinding = this.f٦٦٣٥;
        if (activityUserInfoModifyBinding == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        activityUserInfoModifyBinding.rvPhotos.f٦٨٠٣ = null;
        toast(str);
    }

    @CoreEvent(coreClientClass = IUserClient.class)
    public final void onRequestUserInfo(UserInfo userInfo) {
        if (userInfo != null) {
            if (userInfo.getUid() != this.f٦٦٣٧) {
                userInfo = null;
            }
            if (userInfo != null) {
                getDialogManager().षग़य़ख();
                this.f٦٦٣٨ = userInfo;
                m٦٢٦٣(userInfo);
                m٦٢٦٩();
                m٦٢٦٨();
            }
        }
    }

    @CoreEvent(coreClientClass = IUserClient.class)
    public final void onRequestUserInfoUpdate(UserInfo userInfo) {
        getDialogManager().षग़य़ख();
        if (userInfo != null) {
            if (userInfo.getUid() != this.f٦٦٣٧) {
                userInfo = null;
            }
            if (userInfo != null) {
                toast(getString(R.string.upload_success_wait_review));
                int i = this.f٦٦٣٤;
                if (i == 1 || i == 2) {
                    this.f٦٦٣٤ = 0;
                }
                m٦٢٦٣(userInfo);
            }
        }
    }

    @CoreEvent(coreClientClass = IUserClient.class)
    public final void onRequestUserInfoUpdateError(String str) {
        Intrinsics.checkNotNullParameter(str, "error");
        getDialogManager().षग़य़ख();
        ActivityUserInfoModifyBinding activityUserInfoModifyBinding = this.f٦٦٣٥;
        if (activityUserInfoModifyBinding == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        activityUserInfoModifyBinding.rvPhotos.f٦٨٠٣ = null;
        toast(str);
    }

    @CoreEvent(coreClientClass = IFileCoreClient.class)
    public final void onUpload(String str, String str2, int i) {
        IUserCore core;
        Intrinsics.checkNotNullParameter(str, "requestTag");
        Intrinsics.checkNotNullParameter(str2, "photoUrl");
        if (Intrinsics.ओथऱछ(str, this.f٦٦٣٦)) {
            IUserCore core2 = CoreManager.getCore(IUserCore.class);
            UserInfo userInfo = new UserInfo();
            userInfo.setUid(((IAuthCore) CoreManager.getCore(IAuthCore.class)).getCurrentUid());
            userInfo.setAvatar(str2);
            core2.requestUpdateUserInfo(userInfo);
            ActivityUserInfoModifyBinding activityUserInfoModifyBinding = this.f٦٦٣٥;
            if (activityUserInfoModifyBinding != null) {
                activityUserInfoModifyBinding.rvPhotos.f٦٨٠٣ = null;
                return;
            } else {
                Intrinsics.थछबॼ("_binding");
                throw null;
            }
        }
        if (Intrinsics.ओथऱछ(str, this.f٦٦٣٩)) {
            int i2 = this.f٦٦٣٤;
            if (i2 == 1) {
                Log.d("测试图片压缩", "onUpload -> photoUrl:" + str2);
                IUserCore core3 = CoreManager.getCore(IUserCore.class);
                if (core3 != null) {
                    core3.requestAddPhoto(str2);
                    return;
                }
                return;
            }
            if (i2 == 2) {
                ActivityUserInfoModifyBinding activityUserInfoModifyBinding2 = this.f٦٦٣٥;
                if (activityUserInfoModifyBinding2 == null) {
                    Intrinsics.थछबॼ("_binding");
                    throw null;
                }
                UserPhoto selectUserPhoto = activityUserInfoModifyBinding2.rvPhotos.getSelectUserPhoto();
                if (selectUserPhoto == null || (core = CoreManager.getCore(IUserCore.class)) == null) {
                    return;
                }
                core.replacePhoto(selectUserPhoto, str2);
            }
        }
    }

    @CoreEvent(coreClientClass = IFileCoreClient.class)
    public final void onUploadFail(String str, int i) {
        Intrinsics.checkNotNullParameter(str, "requestTag");
        if (Intrinsics.ओथऱछ(str, this.f٦٦٣٦) || Intrinsics.ओथऱछ(str, this.f٦٦٣٩)) {
            toast(getString(R.string.upload_failed));
            this.f٦٦٣٤ = 0;
            getDialogManager().षग़य़ख();
            ActivityUserInfoModifyBinding activityUserInfoModifyBinding = this.f٦٦٣٥;
            if (activityUserInfoModifyBinding != null) {
                activityUserInfoModifyBinding.rvPhotos.f٦٨٠٣ = null;
            } else {
                Intrinsics.थछबॼ("_binding");
                throw null;
            }
        }
    }

    public final void m٦٢٦١(boolean z) {
        final String str = z ? this.f٦٦٣٦ : this.f٦٦٣٩;
        ArrayList arrayList = new ArrayList(2);
        final int i = 0;
        arrayList.add(new ॼॴतअ.षग़य़ख(getString(R.string.take_pic_upload), new ॼॴतअ.ओथऱछ(this) { // from class: com.dika.mobile.ui.me.user.activity.यॿळप

            public final /* synthetic */ UserInfoModifyActivity f٦٦٩٥;

            {
                this.f٦٦٩٥ = this;
            }

            public final void onClick() {
                String str2 = str;
                UserInfoModifyActivity userInfoModifyActivity = this.f٦٦٩٥;
                switch (i) {
                    case 0:
                        int i2 = UserInfoModifyActivity.f٦٦٢٩;
                        IPhotoCore core = CoreManager.getCore(IPhotoCore.class);
                        if (core != null) {
                            core.pickFromCameraWithCrop(userInfoModifyActivity, 1, 1, str2);
                        }
                        break;
                    case 1:
                        int i3 = UserInfoModifyActivity.f٦٦٢٩;
                        IPhotoCore core2 = CoreManager.getCore(IPhotoCore.class);
                        if (core2 != null) {
                            core2.pickFromGalleryWithCrop(userInfoModifyActivity, 1, 1, str2);
                        }
                        break;
                    default:
                        int i4 = UserInfoModifyActivity.f٦٦٢٩;
                        IPhotoCore core3 = CoreManager.getCore(IPhotoCore.class);
                        if (core3 != null) {
                            core3.pickFromGalleryIncludeGifWithCrop(userInfoModifyActivity, 1, 1, str2);
                        }
                        break;
                }
            }
        }));
        if (this.f٦٦٣٠ == null) {
            final int i2 = 1;
            arrayList.add(new ॼॴतअ.षग़य़ख(getString(R.string.local_album), new ॼॴतअ.ओथऱछ(this) { // from class: com.dika.mobile.ui.me.user.activity.यॿळप

                public final /* synthetic */ UserInfoModifyActivity f٦٦٩٥;

                {
                    this.f٦٦٩٥ = this;
                }

                public final void onClick() {
                    String str2 = str;
                    UserInfoModifyActivity userInfoModifyActivity = this.f٦٦٩٥;
                    switch (i2) {
                        case 0:
                            int i3 = UserInfoModifyActivity.f٦٦٢٩;
                            IPhotoCore core = CoreManager.getCore(IPhotoCore.class);
                            if (core != null) {
                                core.pickFromCameraWithCrop(userInfoModifyActivity, 1, 1, str2);
                            }
                            break;
                        case 1:
                            int i4 = UserInfoModifyActivity.f٦٦٢٩;
                            IPhotoCore core2 = CoreManager.getCore(IPhotoCore.class);
                            if (core2 != null) {
                                core2.pickFromGalleryWithCrop(userInfoModifyActivity, 1, 1, str2);
                            }
                            break;
                        default:
                            int i5 = UserInfoModifyActivity.f٦٦٢٩;
                            IPhotoCore core3 = CoreManager.getCore(IPhotoCore.class);
                            if (core3 != null) {
                                core3.pickFromGalleryIncludeGifWithCrop(userInfoModifyActivity, 1, 1, str2);
                            }
                            break;
                    }
                }
            }));
        } else {
            final int i3 = 2;
            arrayList.add(new ॼॴतअ.षग़य़ख(getString(R.string.local_album), new ॼॴतअ.ओथऱछ(this) { // from class: com.dika.mobile.ui.me.user.activity.यॿळप

                public final /* synthetic */ UserInfoModifyActivity f٦٦٩٥;

                {
                    this.f٦٦٩٥ = this;
                }

                public final void onClick() {
                    String str2 = str;
                    UserInfoModifyActivity userInfoModifyActivity = this.f٦٦٩٥;
                    switch (i3) {
                        case 0:
                            int i4 = UserInfoModifyActivity.f٦٦٢٩;
                            IPhotoCore core = CoreManager.getCore(IPhotoCore.class);
                            if (core != null) {
                                core.pickFromCameraWithCrop(userInfoModifyActivity, 1, 1, str2);
                            }
                            break;
                        case 1:
                            int i5 = UserInfoModifyActivity.f٦٦٢٩;
                            IPhotoCore core2 = CoreManager.getCore(IPhotoCore.class);
                            if (core2 != null) {
                                core2.pickFromGalleryWithCrop(userInfoModifyActivity, 1, 1, str2);
                            }
                            break;
                        default:
                            int i6 = UserInfoModifyActivity.f٦٦٢٩;
                            IPhotoCore core3 = CoreManager.getCore(IPhotoCore.class);
                            if (core3 != null) {
                                core3.pickFromGalleryIncludeGifWithCrop(userInfoModifyActivity, 1, 1, str2);
                            }
                            break;
                    }
                }
            }));
        }
        getDialogManager().ळउॷठ(arrayList, new ॼॴतअ.षग़य़ख(getString(R.string.la), new C١٦٧٦(this, 3)));
    }

    public final void m٦٢٦٢() {
        ActivityUserInfoModifyBinding activityUserInfoModifyBinding = this.f٦٦٣٥;
        if (activityUserInfoModifyBinding == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        hideIME(activityUserInfoModifyBinding.tvNick);
        ActivityUserInfoModifyBinding activityUserInfoModifyBinding2 = this.f٦٦٣٥;
        if (activityUserInfoModifyBinding2 != null) {
            activityUserInfoModifyBinding2.tvNick.clearFocus();
        } else {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
    }

    public final void m٦٢٦٣(UserInfo userInfo) {
        String countryNameStr;
        if (userInfo != null) {
            String nick = userInfo.getNick();
            if (nick != null && nick.length() != 0) {
                ActivityUserInfoModifyBinding activityUserInfoModifyBinding = this.f٦٦٣٥;
                if (activityUserInfoModifyBinding == null) {
                    Intrinsics.थछबॼ("_binding");
                    throw null;
                }
                activityUserInfoModifyBinding.tvNick.setText(userInfo.getNick());
                try {
                    kotlin.छकवध r0 = Result.Companion;
                    ActivityUserInfoModifyBinding activityUserInfoModifyBinding2 = this.f٦٦٣٥;
                    if (activityUserInfoModifyBinding2 == null) {
                        Intrinsics.थछबॼ("_binding");
                        throw null;
                    }
                    activityUserInfoModifyBinding2.tvNick.setSelection(userInfo.getNick().length());
                    Result.constructor-impl(Unit.ओथऱछ);
                } catch (Throwable th) {
                    kotlin.छकवध r3 = Result.Companion;
                    Result.constructor-impl(kotlin.थछबॼ.ओथऱछ(th));
                }
            }
            ActivityUserInfoModifyBinding activityUserInfoModifyBinding3 = this.f٦٦٣٥;
            if (activityUserInfoModifyBinding3 == null) {
                Intrinsics.थछबॼ("_binding");
                throw null;
            }
            activityUserInfoModifyBinding3.rvPhotos.setupUserPhotoView(userInfo);
            ActivityUserInfoModifyBinding activityUserInfoModifyBinding4 = this.f٦٦٣٥;
            if (activityUserInfoModifyBinding4 == null) {
                Intrinsics.थछबॼ("_binding");
                throw null;
            }
            activityUserInfoModifyBinding4.tvDesc.setText(StringUtils.isNotEmpty(userInfo.getUserDesc()) ? userInfo.getUserDesc() : getString(R.string.empty));
            ActivityUserInfoModifyBinding activityUserInfoModifyBinding5 = this.f٦٦٣٥;
            if (activityUserInfoModifyBinding5 == null) {
                Intrinsics.थछबॼ("_binding");
                throw null;
            }
            activityUserInfoModifyBinding5.tvSex.setText(getString(userInfo.getGender() == 1 ? R.string.male : R.string.female));
            ActivityUserInfoModifyBinding activityUserInfoModifyBinding6 = this.f٦٦٣٥;
            if (activityUserInfoModifyBinding6 == null) {
                Intrinsics.थछबॼ("_binding");
                throw null;
            }
            AppCompatTextView appCompatTextView = activityUserInfoModifyBinding6.tvCountry;
            CountryInfo countryInfo = userInfo.getCountryInfo();
            if (countryInfo == null || (countryNameStr = countryInfo.getCountryNameStr(this)) == null) {
                countryNameStr = "";
            }
            appCompatTextView.setText(countryNameStr);
            ActivityUserInfoModifyBinding activityUserInfoModifyBinding7 = this.f٦٦٣٥;
            if (activityUserInfoModifyBinding7 == null) {
                Intrinsics.थछबॼ("_binding");
                throw null;
            }
            activityUserInfoModifyBinding7.tvBirth.setText(AbstractC٣١٩٠.m٩٧٩٩(new Object[]{TimeUtils.getDateTimeString(userInfo.getBirth(), "yyyy-MM-dd")}, 1, Locale.US, "%s", "format(...)"));
            ActivityUserInfoModifyBinding activityUserInfoModifyBinding8 = this.f٦٦٣٥;
            if (activityUserInfoModifyBinding8 == null) {
                Intrinsics.थछबॼ("_binding");
                throw null;
            }
            activityUserInfoModifyBinding8.tvSex.setTextColor(AbstractC٣٨٦٨.getColor(this, userInfo.isNewRegister() ? R.color.color_ff383950 : R.color.d1));
            ActivityUserInfoModifyBinding activityUserInfoModifyBinding9 = this.f٦٦٣٥;
            if (activityUserInfoModifyBinding9 == null) {
                Intrinsics.थछबॼ("_binding");
                throw null;
            }
            com.tongdaxing.erban.libcommon.glide.रझॵऋ.ईॽॺड(activityUserInfoModifyBinding9.civAvatar, userInfo.getAvatar(), 0, userInfo.getGender(), 4);
            ActivityUserInfoModifyBinding activityUserInfoModifyBinding10 = this.f٦٦٣٥;
            if (activityUserInfoModifyBinding10 != null) {
                activityUserInfoModifyBinding10.followSb.setChecked(!userInfo.isDontFollow());
            } else {
                Intrinsics.थछबॼ("_binding");
                throw null;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.ॿशऔठ] */
    public final void m٦٢٦٤() throws IllegalStateException, IllegalArgumentException {
        Object value = this.f٦٦٣١.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ॶज़ॻट.ओथऱछ r0 = (ॶज़ॻट.ओथऱछ) value;
        UserInfo userInfo = this.f٦٦٣٨;
        long birth = userInfo != null ? userInfo.getBirth() : 0L;
        r0.getClass();
        r0.ओथऱछ.दॾउऑ = new ॡज़ऩग.ओथऱछ(birth);
        ॶज़ॻट.षग़य़ख r1 = new ॶज़ॻट.षग़य़ख();
        r1.रझॵऋ = r0.ओथऱछ;
        r1.show(getSupportFragmentManager(), "year_month_day");
    }

    public final void m٦٢٦٥(long j) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j);
        int i = calendar.get(1);
        int i2 = calendar.get(2) + 1;
        int i3 = calendar.get(5);
        StringBuilder sb = new StringBuilder();
        sb.append(i);
        sb.append("-");
        if (i2 < 10) {
            sb.append(0);
            sb.append(i2);
        } else {
            sb.append(i2);
        }
        sb.append("-");
        if (i3 < 10) {
            sb.append(0);
            sb.append(i3);
        } else {
            sb.append(i3);
        }
        IUserCore core = CoreManager.getCore(IUserCore.class);
        if (core != null) {
            UserInfo userInfo = new UserInfo();
            IAuthCore iAuthCore = (IAuthCore) CoreManager.getCore(IAuthCore.class);
            userInfo.setUid(iAuthCore != null ? iAuthCore.getCurrentUid() : 0L);
            userInfo.setBirthStr(sb.toString());
            core.requestUpdateUserInfo(userInfo);
        }
    }

    public final void m٦٢٦٦() {
        this.f٦٦٣٤ = 0;
        ActivityUserInfoModifyBinding activityUserInfoModifyBinding = this.f٦٦٣٥;
        if (activityUserInfoModifyBinding == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        activityUserInfoModifyBinding.rvPhotos.f٦٨٠٣ = null;
        toast(getString(R.string.picker_image_error));
    }

    @Override // p٢٠٤.InterfaceC٣٤٨٠
    public final void mo١٠٢٢٦() {
        CoreManager.getCore(IUserCore.class).requestUserInfo(this.f٦٦٣٧);
    }

    public final void m٦٢٦٨() {
        VipGradeInfo vipGradeInfo = this.f٦٦٣٠;
        if (vipGradeInfo == null) {
            ActivityUserInfoModifyBinding activityUserInfoModifyBinding = this.f٦٦٣٥;
            if (activityUserInfoModifyBinding != null) {
                com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ङछॿश(activityUserInfoModifyBinding.tvHint);
                return;
            } else {
                Intrinsics.थछबॼ("_binding");
                throw null;
            }
        }
        ActivityUserInfoModifyBinding activityUserInfoModifyBinding2 = this.f٦٦٣٥;
        if (activityUserInfoModifyBinding2 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        activityUserInfoModifyBinding2.tvHint.setText(getString(R.string.vip_dialog_hint_senes_upload_gif_private_photo, new Object[]{String.valueOf(vipGradeInfo.getVipGrade())}));
        ActivityUserInfoModifyBinding activityUserInfoModifyBinding3 = this.f٦٦٣٥;
        if (activityUserInfoModifyBinding3 != null) {
            com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ढऒॶख़(activityUserInfoModifyBinding3.tvHint);
        } else {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
    }

    public final void m٦٢٦٩() {
        VipDetailInfo vip;
        VipGradeInfo vipGradeInfo = this.f٦٦٣٢;
        if (vipGradeInfo == null) {
            ActivityUserInfoModifyBinding activityUserInfoModifyBinding = this.f٦٦٣٥;
            if (activityUserInfoModifyBinding != null) {
                activityUserInfoModifyBinding.followBtnFrame.setClickable(true);
                return;
            } else {
                Intrinsics.थछबॼ("_binding");
                throw null;
            }
        }
        ActivityUserInfoModifyBinding activityUserInfoModifyBinding2 = this.f٦٦٣٥;
        if (activityUserInfoModifyBinding2 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        View view = activityUserInfoModifyBinding2.followBtnFrame;
        int vipGrade = vipGradeInfo.getVipGrade();
        UserInfo userInfo = this.f٦٦٣٨;
        view.setClickable(vipGrade > ((userInfo == null || (vip = userInfo.getVip()) == null) ? 0 : vip.getVipGrade()));
    }

    @Override // com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}