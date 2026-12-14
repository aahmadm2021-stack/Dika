package com.dika.mobile.room.audio.activity;

import android.os.Build;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import com.bumptech.glide.ComponentCallbacks2C١٤٢٥;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.dika.mobile.base.activity.AbstractC١٤٤٢;
import com.dika.mobile.room.audio.activity.ScanLocalMusicListActivity;
import com.dika.mobile.room.audio.adapter.LocalMusicListAdapter;
import com.dika.mobile.room.presenter.audio.AudioRoomDetailPresenter;
import com.netease.nimlib.sdk.StatusCode;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.xchat_core.R;
import com.tongdaxing.xchat_core.im.login.INetEaseLoginClient;
import com.tongdaxing.xchat_core.player.IPlayerCore;
import com.tongdaxing.xchat_core.player.IPlayerCoreClient;
import com.tongdaxing.xchat_core.player.bean.LocalMusicInfo;
import com.tongdaxing.xchat_framework.coremanager.CoreEvent;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.util.util.thread.ThreadUtil;
import io.reactivex.internal.observers.ConsumerSingleObserver;
import io.reactivex.internal.operators.single.इॡॵग;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ॺटॸऎ;
import p١٣٦.C٣١٣٣;
import p١٤٥.RunnableC٣١٦٤;
import p١٩٣.InterfaceC٣٤٠٧;
import p٢٦٠.ViewOnClickListenerC٣٧٦٧;
import p٣٢٦.C٤١٨٦;
import p٣٥٠.HandlerC٤٣٠٤;
import चऌय़ट.ओथऱछ;
import मॻईऍ.रझॵऋ;
import ॶऄॡढ.ईॽॺड;
import ॷॴऄच.षग़य़ख;
import ॻक़ॺच.ञठऐॻ;

@CreatePresenter(AudioRoomDetailPresenter.class)
@Metadata
public final class ScanLocalMusicListActivity extends AbstractC١٤٤٢ implements InterfaceC٣٤٠٧ {

    public static final /* synthetic */ int f٤٢٧٤ = 0;

    public List f٤٢٧٥;

    public AppCompatImageView f٤٢٧٦;

    public final Object f٤٢٧٧ = ॺटॸऎ.ओथऱछ(LazyThreadSafetyMode.NONE, new ञठऐॻ(this, 2));

    public final ईॽॺड f٤٢٧٨ = new ईॽॺड(this, 29);

    @Override // com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public final boolean blackStatusBar() {
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, kotlin.ॿशऔठ] */
    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢, com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public final void onDestroy() {
        AppCompatImageView appCompatImageView = this.f٤٢٧٦;
        if (appCompatImageView != null) {
            appCompatImageView.clearAnimation();
        }
        ((HandlerC٤٣٠٤) this.f٤٢٧٧.getValue()).removeCallbacksAndMessages((Object) null);
        super.onDestroy();
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢, com.chad.library.adapter.base.BaseQuickAdapter.OnItemChildClickListener
    public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        LocalMusicInfo localMusicInfo;
        List<LocalMusicInfo> data = ((LocalMusicListAdapter) this.f٤١٦٨).getData();
        Intrinsics.ञड़ख़ॡ(data);
        if (data.isEmpty() || i < 0 || i >= data.size()) {
            data = null;
        }
        if (data == null || (localMusicInfo = (LocalMusicInfo) data.get(i)) == null) {
            return;
        }
        CoreManager.getCore(IPlayerCore.class).addMusicToPlayerList(localMusicInfo);
    }

    @CoreEvent(coreClientClass = INetEaseLoginClient.class)
    public final void onKickedOut(StatusCode statusCode) {
        finish();
    }

    @CoreEvent(coreClientClass = IPlayerCoreClient.class)
    public final void onRefreshLocalMusic(List<? extends LocalMusicInfo> list) {
        ThreadUtil.runOnUiThread(new RunnableC٣١٦٤(22, this, list));
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢, com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public final void onReloadData() {
        checkPermission(this.f٤٢٧٨, R.string.ask_again, Build.VERSION.SDK_INT >= 33 ? "android.permission.READ_MEDIA_AUDIO" : "android.permission.READ_EXTERNAL_STORAGE");
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢
    public final String mo٦٤٤٠() {
        String string = getString(R.string.music_my_local);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢
    public final void mo٦٤٤١() {
        if (CoreManager.getCore(IPlayerCore.class).isRefresh()) {
            Animation animationLoadAnimation = AnimationUtils.loadAnimation(this, R.anim.b0);
            animationLoadAnimation.setInterpolator(new LinearInterpolator());
            AppCompatImageView appCompatImageView = this.f٤٢٧٦;
            if (appCompatImageView != null) {
                appCompatImageView.startAnimation(animationLoadAnimation);
            }
        }
        इॡॵग r0 = CoreManager.getCore(IPlayerCore.class).requestLocalMusicInfos().षग़य़ख(षग़य़ख.ओथऱछ());
        final C٣١٣٣ r1 = new C٣١٣٣(this, 23);
        final int i = 0;
        रझॵऋ r2 = new रझॵऋ() { // from class: ॿऐॻञ.ॺलऎऑ
            public final void accept(Object obj) throws IllegalStateException, IllegalArgumentException {
                Function1 function1 = r1;
                switch (i) {
                    case 0:
                        int i2 = ScanLocalMusicListActivity.f٤٢٧٤;
                        ((C٣١٣٣) function1).invoke(obj);
                        break;
                    default:
                        int i3 = ScanLocalMusicListActivity.f٤٢٧٤;
                        ((C٤١٨٦) function1).invoke(obj);
                        break;
                }
            }
        };
        final C٤١٨٦ r3 = new C٤١٨٦(7);
        final int i2 = 1;
        r0.ञड़ख़ॡ(new ConsumerSingleObserver(r2, new रझॵऋ() { // from class: ॿऐॻञ.ॺलऎऑ
            public final void accept(Object obj) throws IllegalStateException, IllegalArgumentException {
                Function1 function1 = r3;
                switch (i2) {
                    case 0:
                        int i3 = ScanLocalMusicListActivity.f٤٢٧٤;
                        ((C٣١٣٣) function1).invoke(obj);
                        break;
                    default:
                        int i4 = ScanLocalMusicListActivity.f٤٢٧٤;
                        ((C٤١٨٦) function1).invoke(obj);
                        break;
                }
            }
        }));
    }

    public final void m٤١٢٥() throws IllegalStateException, IllegalArgumentException {
        m٣٩٦٧(getString(R.string.music_only_support_mp3), R.mipmap.a1e, this.f٤٢٧٥);
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢
    public final boolean mo٦١٠٣() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢
    public final void mo٦٤٤٢() throws IllegalStateException, IllegalArgumentException {
        AppCompatImageView appCompatImageViewFindViewById = findViewById(R.id.ab8);
        this.f٤٢٧٦ = appCompatImageViewFindViewById;
        if (appCompatImageViewFindViewById != null) {
            appCompatImageViewFindViewById.setOnClickListener(new ViewOnClickListenerC٣٧٦٧(this, 17));
        }
        ImageView imageViewFindViewById = findViewById(R.id.a5u);
        if (imageViewFindViewById != null) {
            ComponentCallbacks2C١٤٢٥.m٣٩٢٤(imageViewFindViewById.getContext()).ऍरछय(R.mipmap.la).ॺॴॸह(new ओथऱछ(25, 3)).ञसअढ(R.mipmap.la).ॿगक़ढ(R.mipmap.la).m٣٩١١(imageViewFindViewById);
        }
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢
    public final int mo٦٤٤٣() {
        return R.layout.bj;
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢
    public final void mo٦٤٤٦() {
        ((LocalMusicListAdapter) this.f٤١٦٨).setOnItemChildClickListener(this);
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢
    public final BaseQuickAdapter mo٦٤٤٧() {
        return new LocalMusicListAdapter();
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢
    public final boolean mo٦١٠٧() {
        return false;
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢, com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}