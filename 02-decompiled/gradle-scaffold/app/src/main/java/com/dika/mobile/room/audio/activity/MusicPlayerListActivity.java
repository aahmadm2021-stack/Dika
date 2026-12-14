package com.dika.mobile.room.audio.activity;

import android.content.Intent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.C٠١١٣;
import androidx.constraintlayout.widget.Group;
import com.blankj.utilcode.util.C١٣٠٧;
import com.bumptech.glide.ComponentCallbacks2C١٤٢٥;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.dika.mobile.base.activity.AbstractC١٤٤٢;
import com.dika.mobile.room.audio.activity.MusicPlayerListActivity;
import com.dika.mobile.room.audio.adapter.MusicPlayerListAdapter;
import com.dika.mobile.room.audio.widget.VoiceSeekView;
import com.dika.mobile.room.avroom.widget.room.ViewOnClickListenerC١٥٧٢;
import com.dika.mobile.room.presenter.audio.AudioRoomDetailPresenter;
import com.netease.nimlib.sdk.StatusCode;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.erban.libcommon.ext.ॺलऎऑ;
import com.tongdaxing.xchat_core.R;
import com.tongdaxing.xchat_core.im.login.INetEaseLoginClient;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.player.IPlayerCore;
import com.tongdaxing.xchat_core.player.IPlayerCoreClient;
import com.tongdaxing.xchat_core.player.bean.LocalMusicInfo;
import com.tongdaxing.xchat_framework.coremanager.CoreEvent;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.util.util.thread.ThreadUtil;
import io.reactivex.internal.observers.ConsumerSingleObserver;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.ॺटॸऎ;
import p١٤٥.RunnableC٣١٦٤;
import p١٩٣.InterfaceC٣٤٠٧;
import p٣٠٩.ViewOnKeyListenerC٤٠٣٩;
import p٣٢٦.C٤١٨٦;
import p٣٥٠.C٤٣٠٥;
import p٣٥٠.HandlerC٤٣٠٦;
import चऌय़ट.ओथऱछ;
import ॶऄॡढ.ईॽॺड;
import ॷॴऄच.षग़य़ख;
import ॻक़ॺच.ञठऐॻ;

@CreatePresenter(AudioRoomDetailPresenter.class)
@Metadata
public final class MusicPlayerListActivity extends AbstractC١٤٤٢ implements InterfaceC٣٤٠٧ {

    public static final /* synthetic */ int f٤٢٥٤ = 0;

    public Group f٤٢٥٥;

    public EditText f٤٢٥٦;

    public LocalMusicInfo f٤٢٥٧;

    public ImageView f٤٢٥٨;

    public ImageView f٤٢٥٩;

    public List f٤٢٦٠;

    public ImageView f٤٢٦١;

    public Group f٤٢٦٢;

    public AppCompatImageView f٤٢٦٣;

    public ImageView f٤٢٦٤;

    public ImageView f٤٢٦٥;

    public AppCompatTextView f٤٢٦٧;

    public TextView f٤٢٦٨;

    public View f٤٢٦٩;

    public VoiceSeekView f٤٢٧٠;

    public AppCompatImageView f٤٢٧١;

    public AppCompatTextView f٤٢٧٣;

    public String f٤٢٧٢ = "";

    public final Object f٤٢٦٦ = ॺटॸऎ.ओथऱछ(LazyThreadSafetyMode.NONE, new ञठऐॻ(this, 1));

    /* JADX WARN: Code duplicated, block: B:19:0x004b  */
    /* JADX WARN: Code duplicated, block: B:33:0x0051 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:0x005c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:0x006b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:38:0x0019 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x0019 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:0x0019 A[SYNTHETIC] */
    public static final void m٤١١٤(MusicPlayerListActivity musicPlayerListActivity, String str) {
        ArrayList arrayList;
        String artistNames;
        Locale locale;
        String lowerCase;
        String lowerCase2;
        musicPlayerListActivity.f٤٢٧٢ = str;
        if (str == null || str.length() == 0) {
            musicPlayerListActivity.m٤١١٥();
            return;
        }
        List list = musicPlayerListActivity.f٤٢٦٠;
        if (list != null) {
            arrayList = new ArrayList();
            for (Object obj : list) {
                LocalMusicInfo localMusicInfo = (LocalMusicInfo) obj;
                String songName = localMusicInfo.getSongName();
                if (songName != null) {
                    Locale locale2 = Locale.ROOT;
                    String lowerCase3 = songName.toLowerCase(locale2);
                    Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
                    if (lowerCase3 != null) {
                        String lowerCase4 = musicPlayerListActivity.f٤٢٧٢.toLowerCase(locale2);
                        Intrinsics.checkNotNullExpressionValue(lowerCase4, "toLowerCase(...)");
                        if (!StringsKt.इरउच(lowerCase3, lowerCase4, false)) {
                            artistNames = localMusicInfo.getArtistNames();
                            if (artistNames != null) {
                                locale = Locale.ROOT;
                                lowerCase = artistNames.toLowerCase(locale);
                                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                                if (lowerCase != null) {
                                    lowerCase2 = musicPlayerListActivity.f٤٢٧٢.toLowerCase(locale);
                                    Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                                    if (StringsKt.इरउच(lowerCase, lowerCase2, false)) {
                                    }
                                }
                            }
                        }
                        arrayList.add(obj);
                    } else {
                        artistNames = localMusicInfo.getArtistNames();
                        if (artistNames != null) {
                            locale = Locale.ROOT;
                            lowerCase = artistNames.toLowerCase(locale);
                            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                            if (lowerCase != null) {
                                lowerCase2 = musicPlayerListActivity.f٤٢٧٢.toLowerCase(locale);
                                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                                if (StringsKt.इरउच(lowerCase, lowerCase2, false)) {
                                    arrayList.add(obj);
                                }
                            }
                        }
                    }
                } else {
                    artistNames = localMusicInfo.getArtistNames();
                    if (artistNames != null) {
                        locale = Locale.ROOT;
                        lowerCase = artistNames.toLowerCase(locale);
                        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                        if (lowerCase != null) {
                            lowerCase2 = musicPlayerListActivity.f٤٢٧٢.toLowerCase(locale);
                            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                            if (StringsKt.इरउच(lowerCase, lowerCase2, false)) {
                                arrayList.add(obj);
                            }
                        }
                    }
                }
            }
        } else {
            arrayList = null;
        }
        musicPlayerListActivity.m٣٩٦٧(musicPlayerListActivity.getString(R.string.music_must_mp3), R.mipmap.a18, arrayList);
    }

    @Override // com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public final boolean blackStatusBar() {
        return false;
    }

    @CoreEvent(coreClientClass = IPlayerCoreClient.class)
    public final void onCurrentMusicUpdate(LocalMusicInfo localMusicInfo) {
        this.f٤٢٥٧ = localMusicInfo;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.ॿशऔठ] */
    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢, com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public final void onDestroy() {
        ((HandlerC٤٣٠٦) this.f٤٢٦٦.getValue()).removeCallbacksAndMessages((Object) null);
        super.onDestroy();
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢, com.chad.library.adapter.base.BaseQuickAdapter.OnItemChildClickListener
    public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        LocalMusicInfo localMusicInfo;
        List<LocalMusicInfo> data = ((MusicPlayerListAdapter) this.f٤١٦٨).getData();
        Intrinsics.ञड़ख़ॡ(data);
        if (data.isEmpty() || i < 0 || i >= data.size()) {
            data = null;
        }
        if (data == null || (localMusicInfo = (LocalMusicInfo) data.get(i)) == null) {
            return;
        }
        CoreManager.getCore(IPlayerCore.class).deleteMusicFromPlayerList(localMusicInfo);
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢, com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
    public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        LocalMusicInfo localMusicInfo;
        if (!AvRoomDataManager.get().isOwnerOnMic()) {
            C١٣٠٧.m٣٥٤١(getString(R.string.play_music_hint_need_on_mic), new Object[0]);
            return;
        }
        List<LocalMusicInfo> data = ((MusicPlayerListAdapter) this.f٤١٦٨).getData();
        Intrinsics.ञड़ख़ॡ(data);
        if (data.isEmpty() || i < 0 || i >= data.size()) {
            data = null;
        }
        if (data == null || (localMusicInfo = (LocalMusicInfo) data.get(i)) == null) {
            return;
        }
        CoreManager.getCore(IPlayerCore.class).play(localMusicInfo);
    }

    @CoreEvent(coreClientClass = INetEaseLoginClient.class)
    public final void onKickedOut(StatusCode statusCode) {
        Intrinsics.checkNotNullParameter(statusCode, "code");
        finish();
    }

    @CoreEvent(coreClientClass = IPlayerCoreClient.class)
    public final void onMusicPause(LocalMusicInfo localMusicInfo) {
        this.f٤٢٥٧ = localMusicInfo;
        m٤١١٦();
    }

    @CoreEvent(coreClientClass = IPlayerCoreClient.class)
    public final void onMusicPlaying(LocalMusicInfo localMusicInfo) {
        this.f٤٢٥٧ = localMusicInfo;
        m٤١١٦();
        BaseQuickAdapter baseQuickAdapter = this.f٤١٦٨;
        ((MusicPlayerListAdapter) baseQuickAdapter).notifyItemRangeChanged(0, ((MusicPlayerListAdapter) baseQuickAdapter).getItemCount());
    }

    @CoreEvent(coreClientClass = IPlayerCoreClient.class)
    public final void onMusicStop() {
        this.f٤٢٥٧ = null;
        CoreManager.getCore(IPlayerCore.class).setCurrent((LocalMusicInfo) null);
        m٤١١٦();
        BaseQuickAdapter baseQuickAdapter = this.f٤١٦٨;
        ((MusicPlayerListAdapter) baseQuickAdapter).notifyItemRangeChanged(0, ((MusicPlayerListAdapter) baseQuickAdapter).getItemCount());
    }

    @CoreEvent(coreClientClass = IPlayerCoreClient.class)
    public final void onRefreshPlayerList(List<? extends LocalMusicInfo> list) {
        ThreadUtil.runOnUiThread(new RunnableC٣١٦٤(21, this, list));
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢, com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public final void onReloadData() {
        startActivity(new Intent(this, ScanLocalMusicListActivity.class));
    }

    @Override // com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public final void showKeyboard(boolean z) {
        Object systemService = getSystemService("input_method");
        InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
        if (z) {
            EditText editText = this.f٤٢٥٦;
            if (editText != null) {
                editText.requestFocus();
            }
            if (inputMethodManager != null) {
                inputMethodManager.showSoftInput(this.f٤٢٥٦, 1);
                return;
            }
            return;
        }
        if (inputMethodManager != null) {
            EditText editText2 = this.f٤٢٥٦;
            inputMethodManager.hideSoftInputFromWindow(editText2 != null ? editText2.getWindowToken() : null, 2);
        }
        EditText editText3 = this.f٤٢٥٦;
        if (editText3 != null) {
            editText3.clearFocus();
        }
    }

    public final void m٤١١٥() {
        m٣٩٦٧(getString(R.string.music_must_mp3), R.mipmap.a18, this.f٤٢٦٠);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0052  */
    /* JADX WARN: Code duplicated, block: B:30:0x0056  */
    public final void m٤١١٦() {
        AppCompatTextView appCompatTextView;
        LocalMusicInfo localMusicInfo = this.f٤٢٥٧;
        if (localMusicInfo != null) {
            AppCompatTextView appCompatTextView2 = this.f٤٢٧٣;
            if (appCompatTextView2 != null) {
                appCompatTextView2.setText(localMusicInfo.getSongName());
            }
            int state = CoreManager.getCore(IPlayerCore.class).getState();
            AppCompatImageView appCompatImageView = this.f٤٢٧١;
            if (appCompatImageView != null) {
                appCompatImageView.setImageResource(state == 1 ? R.mipmap.a1b : R.mipmap.a1a);
            }
            CharSequence artistNames = localMusicInfo.getArtistNames();
            Unit unit = null;
            if (artistNames == null) {
                appCompatTextView = this.f٤٢٦٧;
                if (appCompatTextView != null) {
                    appCompatTextView.setVisibility(8);
                    unit = Unit.ओथऱछ;
                }
            } else {
                if (artistNames.length() <= 0) {
                    artistNames = null;
                }
                if (artistNames == null) {
                    appCompatTextView = this.f٤٢٦٧;
                    if (appCompatTextView != null) {
                        appCompatTextView.setVisibility(8);
                        unit = Unit.ओथऱछ;
                    }
                } else {
                    Unit unit2 = this.f٤٢٦٧;
                    if (unit2 != null) {
                        unit2.setText(artistNames);
                        unit2.setVisibility(0);
                    } else {
                        unit2 = null;
                    }
                    if (unit2 == null) {
                        appCompatTextView = this.f٤٢٦٧;
                        if (appCompatTextView != null) {
                            appCompatTextView.setVisibility(8);
                            unit = Unit.ओथऱछ;
                        }
                    } else {
                        unit = unit2;
                    }
                }
            }
            if (unit != null) {
                return;
            }
        }
        AppCompatTextView appCompatTextView3 = this.f٤٢٧٣;
        if (appCompatTextView3 != null) {
            appCompatTextView3.setText(getString(R.string.music_no_play));
        }
        AppCompatTextView appCompatTextView4 = this.f٤٢٦٧;
        if (appCompatTextView4 != null) {
            appCompatTextView4.setVisibility(8);
        }
        AppCompatImageView appCompatImageView2 = this.f٤٢٧١;
        if (appCompatImageView2 != null) {
            appCompatImageView2.setImageResource(R.mipmap.a1a);
            Unit unit3 = Unit.ओथऱछ;
        }
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢
    public final String mo٦٤٤٠() {
        String string = getString(R.string.my_music_play);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢
    public final void mo٦٤٤١() {
        CoreManager.getCore(IPlayerCore.class).requestPlayerListLocalMusicInfos().षग़य़ख(षग़य़ख.ओथऱछ()).ञड़ख़ॡ(new ConsumerSingleObserver(new ईॽॺड(new C٤٣٠٥(this, 0), 27), new ईॽॺड(new C٤١٨٦(6), 28)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢
    public final void mo٦٤٤٢() throws IllegalStateException, IllegalArgumentException {
        this.f٤٢٦١ = findViewById(R.id.a5u);
        this.f٤٢٥٥ = (Group) findViewById(R.id.yu);
        this.f٤٢٦٢ = (Group) findViewById(R.id.yi);
        this.f٤٢٦٥ = findViewById(R.id.btn_back);
        this.f٤٢٦٤ = findViewById(R.id.btn_add);
        this.f٤٢٥٩ = findViewById(R.id.btn_search);
        this.f٤٢٦٨ = findViewById(R.id.btn_cancel_search);
        this.f٤٢٥٦ = findViewById(R.id.et_search);
        this.f٤٢٥٨ = findViewById(R.id.btn_edit_clear);
        this.f٤٢٧١ = findViewById(R.id.aa_);
        this.f٤٢٧٣ = findViewById(R.id.ba4);
        this.f٤٢٦٧ = findViewById(R.id.b3m);
        this.f٤٢٧٠ = findViewById(R.id.akq);
        this.f٤٢٦٩ = findViewById(R.id.gd);
        this.f٤٢٦٣ = findViewById(R.id.aa9);
        ImageView imageView = this.f٤٢٦١;
        if (imageView != null) {
            ComponentCallbacks2C١٤٢٥.m٣٩٢٤(imageView.getContext()).ऍरछय(R.mipmap.la).ॺॴॸह(new ओथऱछ(25, 3)).ञसअढ(R.mipmap.la).ॿगक़ढ(R.mipmap.la).m٣٩١١(imageView);
        }
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢
    public final int mo٦٤٤٣() {
        return R.layout.b2;
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢
    public final void mo٦٤٤٦() {
        AppCompatImageView appCompatImageView = this.f٤٢٧١;
        if (appCompatImageView != null) {
            final int i = 0;
            appCompatImageView.setOnClickListener(new View.OnClickListener(this) { // from class: ॿऐॻञ.षग़य़ख

                public final /* synthetic */ MusicPlayerListActivity f١٤٨١٦;

                {
                    this.f١٤٨١٦ = this;
                }

                public final void onClick(View view) {
                    MusicPlayerListActivity musicPlayerListActivity = this.f١٤٨١٦;
                    switch (i) {
                        case 0:
                            int i2 = MusicPlayerListActivity.f٤٢٥٤;
                            musicPlayerListActivity.getClass();
                            if (!AvRoomDataManager.get().isOwnerOnMic()) {
                                C١٣٠٧.m٣٥٤١(musicPlayerListActivity.getString(R.string.play_music_hint_need_on_mic), new Object[0]);
                            } else {
                                int state = CoreManager.getCore(IPlayerCore.class).getState();
                                if (state == 1) {
                                    CoreManager.getCore(IPlayerCore.class).pause();
                                } else if (state == 2) {
                                    int iPlay = CoreManager.getCore(IPlayerCore.class).play((LocalMusicInfo) null);
                                    if ((iPlay < 0 ? Integer.valueOf(iPlay) : null) != null) {
                                        musicPlayerListActivity.toast(musicPlayerListActivity.getString(R.string.music_play_failed_text));
                                    }
                                } else {
                                    int iPlayNext = CoreManager.getCore(IPlayerCore.class).playNext();
                                    if (iPlayNext < 0) {
                                        if (iPlayNext != -3) {
                                            musicPlayerListActivity.toast(musicPlayerListActivity.getString(R.string.music_play_failed_text));
                                        } else {
                                            musicPlayerListActivity.toast(musicPlayerListActivity.getString(R.string.music_play_list_empty));
                                        }
                                    }
                                }
                            }
                            break;
                        default:
                            ॺलऎऑ.ओठउख(musicPlayerListActivity.f٤٢٧٠, true);
                            break;
                    }
                }
            });
        }
        AppCompatImageView appCompatImageView2 = this.f٤٢٦٣;
        if (appCompatImageView2 != null) {
            final int i2 = 1;
            appCompatImageView2.setOnClickListener(new View.OnClickListener(this) { // from class: ॿऐॻञ.षग़य़ख

                public final /* synthetic */ MusicPlayerListActivity f١٤٨١٦;

                {
                    this.f١٤٨١٦ = this;
                }

                public final void onClick(View view) {
                    MusicPlayerListActivity musicPlayerListActivity = this.f١٤٨١٦;
                    switch (i2) {
                        case 0:
                            int i3 = MusicPlayerListActivity.f٤٢٥٤;
                            musicPlayerListActivity.getClass();
                            if (!AvRoomDataManager.get().isOwnerOnMic()) {
                                C١٣٠٧.m٣٥٤١(musicPlayerListActivity.getString(R.string.play_music_hint_need_on_mic), new Object[0]);
                            } else {
                                int state = CoreManager.getCore(IPlayerCore.class).getState();
                                if (state == 1) {
                                    CoreManager.getCore(IPlayerCore.class).pause();
                                } else if (state == 2) {
                                    int iPlay = CoreManager.getCore(IPlayerCore.class).play((LocalMusicInfo) null);
                                    if ((iPlay < 0 ? Integer.valueOf(iPlay) : null) != null) {
                                        musicPlayerListActivity.toast(musicPlayerListActivity.getString(R.string.music_play_failed_text));
                                    }
                                } else {
                                    int iPlayNext = CoreManager.getCore(IPlayerCore.class).playNext();
                                    if (iPlayNext < 0) {
                                        if (iPlayNext != -3) {
                                            musicPlayerListActivity.toast(musicPlayerListActivity.getString(R.string.music_play_failed_text));
                                        } else {
                                            musicPlayerListActivity.toast(musicPlayerListActivity.getString(R.string.music_play_list_empty));
                                        }
                                    }
                                }
                            }
                            break;
                        default:
                            ॺलऎऑ.ओठउख(musicPlayerListActivity.f٤٢٧٠, true);
                            break;
                    }
                }
            });
        }
        View view = this.f٤٢٦٩;
        if (view != null) {
            view.setOnClickListener(new ViewOnClickListenerC١٥٧٢(4));
        }
        ॺलऎऑ.दॾउऑ(this.f٤٢٦٥, new C٤٣٠٥(this, 9));
        ॺलऎऑ.दॾउऑ(this.f٤٢٦٤, new C٤٣٠٥(this, 10));
        ॺलऎऑ.दॾउऑ(this.f٤٢٥٩, new C٤٣٠٥(this, 1));
        ॺलऎऑ.दॾउऑ(this.f٤٢٦٨, new C٤٣٠٥(this, 2));
        ॺलऎऑ.दॾउऑ(this.f٤٢٥٨, new C٤٣٠٥(this, 3));
        EditText editText = this.f٤٢٥٦;
        if (editText != null) {
            editText.setOnKeyListener(new ViewOnKeyListenerC٤٠٣٩(this, 1));
        }
        EditText editText2 = this.f٤٢٥٦;
        if (editText2 != null) {
            editText2.addTextChangedListener(new C٠١١٣(this, 5));
        }
        ((MusicPlayerListAdapter) this.f٤١٦٨).setOnItemClickListener(this);
        ((MusicPlayerListAdapter) this.f٤١٦٨).setOnItemChildClickListener(this);
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢
    public final BaseQuickAdapter mo٦٤٤٧() {
        return new MusicPlayerListAdapter();
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢, com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}