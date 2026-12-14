package com.dika.mobile.ui.me.user.activity;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import com.blankj.utilcode.util.AbstractC١٢٩٥;
import com.blankj.utilcode.util.AbstractC١٣١٠;
import com.bumptech.glide.AbstractC١٤١٧;
import com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣;
import com.dika.mobile.base.fragment.ViewOnClickListenerC١٤٤٨;
import com.dika.mobile.ui.me.presenter.MinePresenter;
import com.dika.mobile.ui.me.user.adapter.RelationshipTypeAdapter;
import com.juxiao.androidx.widget.DrawableTextView;
import com.tongdaxing.erban.databinding.ActivityMyRelationshipChangeBinding;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.xchat_core.AppGlobalVariable;
import com.tongdaxing.xchat_core.R;
import com.tongdaxing.xchat_core.bean.relationship.RelationshipInfo;
import com.tongdaxing.xchat_core.bean.relationship.RelationshipUserInfo;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p١٨٩.InterfaceC٣٣٨٧;

@CreatePresenter(MinePresenter.class)
@Metadata
public final class MyRelationshipChangeActivity extends AbstractViewOnClickListenerC١٤٤٣ implements InterfaceC٣٣٨٧ {

    public static final /* synthetic */ int f٦٥٩٥ = 0;

    public ActivityMyRelationshipChangeBinding f٦٥٩٦;

    public RelationshipInfo f٦٥٩٧;

    public long f٦٥٩٨;

    public int f٦٥٩٩;

    public final RelationshipTypeAdapter f٦٦٠٠ = new RelationshipTypeAdapter();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ActivityMyRelationshipChangeBinding activityMyRelationshipChangeBindingInflate = ActivityMyRelationshipChangeBinding.inflate(getLayoutInflater());
        this.f٦٥٩٦ = activityMyRelationshipChangeBindingInflate;
        setContentView(activityMyRelationshipChangeBindingInflate.getRoot());
        Class<RelationshipInfo> cls = RelationshipInfo.class;
        Object obj = AbstractC١٣١٠.m٣٥٤٣().ञड़ख़ॡ(getIntent().getStringExtra("data"), cls);
        Class<RelationshipInfo> cls2 = (Class) com.google.gson.internal.अधबह.ओथऱछ.get(cls);
        RelationshipInfo relationshipInfo = (RelationshipInfo) (cls2 != null ? cls2 : RelationshipInfo.class).cast(obj);
        this.f٦٥٩٧ = relationshipInfo;
        this.f٦٥٩٨ = relationshipInfo != null ? relationshipInfo.getRecUid() : 0L;
        RelationshipInfo relationshipInfo2 = this.f٦٥٩٧;
        this.f٦٥٩٩ = relationshipInfo2 != null ? relationshipInfo2.getBindType() : 0;
        ActivityMyRelationshipChangeBinding activityMyRelationshipChangeBinding = this.f٦٥٩٦;
        if (activityMyRelationshipChangeBinding == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        back(activityMyRelationshipChangeBinding.toolbar);
        ActivityMyRelationshipChangeBinding activityMyRelationshipChangeBinding2 = this.f٦٥٩٦;
        if (activityMyRelationshipChangeBinding2 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        activityMyRelationshipChangeBinding2.toolbar.setOnRightBtnClickListener(new ViewOnClickListenerC١٤٤٨(this, 17));
        C١٦٧٨ r13 = new C١٦٧٨(this);
        RelationshipTypeAdapter relationshipTypeAdapter = this.f٦٦٠٠;
        relationshipTypeAdapter.setOnItemClickListener(r13);
        ActivityMyRelationshipChangeBinding activityMyRelationshipChangeBinding3 = this.f٦٥٩٦;
        if (activityMyRelationshipChangeBinding3 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.दॾउऑ(activityMyRelationshipChangeBinding3.btn, new C١٦٨٩(this, 0));
        ActivityMyRelationshipChangeBinding activityMyRelationshipChangeBinding4 = this.f٦٥٩٦;
        if (activityMyRelationshipChangeBinding4 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.दॾउऑ(activityMyRelationshipChangeBinding4.avatar2, new C١٦٨٩(this, 1));
        RelationshipInfo relationshipInfo3 = this.f٦٥٩٧;
        if (relationshipInfo3 != null) {
            ActivityMyRelationshipChangeBinding activityMyRelationshipChangeBinding5 = this.f٦٥٩٦;
            if (activityMyRelationshipChangeBinding5 == null) {
                Intrinsics.थछबॼ("_binding");
                throw null;
            }
            activityMyRelationshipChangeBinding5.time.setText(getString(R.string.room_background_d, new Object[]{String.valueOf((System.currentTimeMillis() - relationshipInfo3.getBindTime()) / 86400000)}));
            ActivityMyRelationshipChangeBinding activityMyRelationshipChangeBinding6 = this.f٦٥٩٦;
            if (activityMyRelationshipChangeBinding6 == null) {
                Intrinsics.थछबॼ("_binding");
                throw null;
            }
            activityMyRelationshipChangeBinding6.num.setText(relationshipInfo3.getPointStr());
            RelationshipUserInfo uidDto = relationshipInfo3.getUidDto();
            if (uidDto != null) {
                ActivityMyRelationshipChangeBinding activityMyRelationshipChangeBinding7 = this.f٦٥٩٦;
                if (activityMyRelationshipChangeBinding7 == null) {
                    Intrinsics.थछबॼ("_binding");
                    throw null;
                }
                ImageView imageView = activityMyRelationshipChangeBinding7.avatar1;
                String avatar = uidDto.getAvatar();
                int i = AbstractC١٢٩٥.m٣٥١١(52.0f);
                uidDto.getGender();
                com.tongdaxing.erban.libcommon.glide.रझॵऋ.इॡॵग(imageView, avatar, true, i);
                ActivityMyRelationshipChangeBinding activityMyRelationshipChangeBinding8 = this.f٦٥٩٦;
                if (activityMyRelationshipChangeBinding8 == null) {
                    Intrinsics.थछबॼ("_binding");
                    throw null;
                }
                activityMyRelationshipChangeBinding8.name1.setText(uidDto.getNick());
                ActivityMyRelationshipChangeBinding activityMyRelationshipChangeBinding9 = this.f٦٥٩٦;
                if (activityMyRelationshipChangeBinding9 == null) {
                    Intrinsics.थछबॼ("_binding");
                    throw null;
                }
                activityMyRelationshipChangeBinding9.gender1.setImageResource(uidDto.getGender() == 2 ? R.mipmap.a5a : R.mipmap.a5_);
            }
            RelationshipUserInfo recDto = relationshipInfo3.getRecDto();
            if (recDto != null) {
                ActivityMyRelationshipChangeBinding activityMyRelationshipChangeBinding10 = this.f٦٥٩٦;
                if (activityMyRelationshipChangeBinding10 == null) {
                    Intrinsics.थछबॼ("_binding");
                    throw null;
                }
                ImageView imageView2 = activityMyRelationshipChangeBinding10.avatar2;
                String avatar2 = recDto.getAvatar();
                int i2 = AbstractC١٢٩٥.m٣٥١١(52.0f);
                recDto.getGender();
                com.tongdaxing.erban.libcommon.glide.रझॵऋ.इॡॵग(imageView2, avatar2, true, i2);
                ActivityMyRelationshipChangeBinding activityMyRelationshipChangeBinding11 = this.f٦٥٩٦;
                if (activityMyRelationshipChangeBinding11 == null) {
                    Intrinsics.थछबॼ("_binding");
                    throw null;
                }
                activityMyRelationshipChangeBinding11.name2.setText(recDto.getNick());
                ActivityMyRelationshipChangeBinding activityMyRelationshipChangeBinding12 = this.f٦٥٩٦;
                if (activityMyRelationshipChangeBinding12 == null) {
                    Intrinsics.थछबॼ("_binding");
                    throw null;
                }
                activityMyRelationshipChangeBinding12.gender2.setImageResource(recDto.getGender() == 2 ? R.mipmap.a5a : R.mipmap.a5_);
            }
            ArrayList arrayList = new ArrayList();
            for (int i3 = 1; i3 < 6; i3++) {
                if (i3 != relationshipInfo3.getBindType()) {
                    arrayList.add(Integer.valueOf(i3));
                }
            }
            ActivityMyRelationshipChangeBinding activityMyRelationshipChangeBinding13 = this.f٦٥٩٦;
            if (activityMyRelationshipChangeBinding13 == null) {
                Intrinsics.थछबॼ("_binding");
                throw null;
            }
            activityMyRelationshipChangeBinding13.listType.setAdapter(relationshipTypeAdapter);
            m٦٢٢١();
            relationshipTypeAdapter.setNewData(arrayList);
        }
    }

    @Override // p١٨٩.InterfaceC٣٣٨٧
    public final void mo١٠٠٩١() {
        finish();
    }

    public final void m٦٢٢١() {
        int i;
        int i2 = this.f٦٥٩٩;
        if (i2 == 1) {
            i = R.string.bg_myrelationship_cp_s;
        } else if (i2 == 2) {
            i = R.string.bg_myrelationship_fri_s;
        } else if (i2 == 3) {
            i = R.string.bg_myrelationship_bro_s;
        } else if (i2 != 4) {
            i = i2 != 5 ? 0 : R.string.bg_myrelationship_fam_s;
        } else {
            i = R.string.bg_myrelationship_sis_s;
        }
        String resourceOnlinePathById = i > 0 ? AppGlobalVariable.INSTANCE.getResourceOnlinePathById(i) : "";
        ActivityMyRelationshipChangeBinding activityMyRelationshipChangeBinding = this.f٦٥٩٦;
        if (activityMyRelationshipChangeBinding == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        com.tongdaxing.erban.libcommon.glide.रझॵऋ.थछबॼ(activityMyRelationshipChangeBinding.bg1, resourceOnlinePathById);
        ActivityMyRelationshipChangeBinding activityMyRelationshipChangeBinding2 = this.f٦٥٩٦;
        if (activityMyRelationshipChangeBinding2 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        activityMyRelationshipChangeBinding2.icon.setImageResource(AbstractC١٤١٧.m٣٨٦٧(this.f٦٥٩٩));
        ActivityMyRelationshipChangeBinding activityMyRelationshipChangeBinding3 = this.f٦٥٩٦;
        if (activityMyRelationshipChangeBinding3 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        activityMyRelationshipChangeBinding3.time.setBackgroundResource(AbstractC١٤١٧.m٣٨٧٢(this.f٦٥٩٩));
        ActivityMyRelationshipChangeBinding activityMyRelationshipChangeBinding4 = this.f٦٥٩٦;
        if (activityMyRelationshipChangeBinding4 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        DrawableTextView drawableTextView = activityMyRelationshipChangeBinding4.btn;
        int i3 = this.f٦٥٩٩;
        RelationshipInfo relationshipInfo = this.f٦٥٩٧;
        drawableTextView.छकवध(getColor(i3 == (relationshipInfo != null ? relationshipInfo.getBindType() : 0) ? R.color.br : R.color.color_15073F_100));
        int i4 = this.f٦٥٩٩;
        RelationshipTypeAdapter relationshipTypeAdapter = this.f٦٦٠٠;
        if (relationshipTypeAdapter.f٦٧٣٥ == i4) {
            return;
        }
        relationshipTypeAdapter.f٦٧٣٥ = i4;
        relationshipTypeAdapter.notifyDataSetChanged();
    }

    @Override // com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}