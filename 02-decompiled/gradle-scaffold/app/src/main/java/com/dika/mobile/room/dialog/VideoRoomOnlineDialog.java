package com.dika.mobile.room.dialog;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.recyclerview.widget.AbstractC٠٨٥٩;
import androidx.recyclerview.widget.C٠٨١٥;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.InterfaceC٠٩٦٦;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.blankj.utilcode.util.C١٣٠٧;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.dika.mobile.base.fragment.AbstractC١٤٥١;
import com.dika.mobile.room.avroom.adapter.video.VideoRoomOnlineUserAdapter;
import com.dika.mobile.ui.web.activity.CommonWebViewActivity;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.xchat_core.R;
import com.tongdaxing.xchat_core.bean.IMChatRoomMember;
import com.tongdaxing.xchat_core.bean.user.SVipDetailInfo;
import com.tongdaxing.xchat_core.constant.BaseUrl;
import com.tongdaxing.xchat_core.room.presenter.HomePartyUserListPresenter;
import com.tongdaxing.xchat_core.room.view.IHomePartyUserListView;
import com.tongdaxing.xchat_framework.util.util.NetworkUtils;
import java.util.Collection;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import p٠١٥.AbstractC٢٤٢٧;
import p٠١٨.AbstractC٢٤٤٠;
import p٢٥٧.AbstractC٣٧٤٧;

@CreatePresenter(HomePartyUserListPresenter.class)
@Metadata
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Auth / Verified / Guest Gated
 * Detected Roles: Video Live Room (Camera / Stream)
 */
public final class VideoRoomOnlineDialog extends AbstractC١٤٥١<IHomePartyUserListView, HomePartyUserListPresenter> implements InterfaceC٠٩٦٦, BaseQuickAdapter.OnItemClickListener, BaseQuickAdapter.RequestLoadMoreListener, IHomePartyUserListView, BaseQuickAdapter.OnItemChildClickListener {

    public static final /* synthetic */ kotlin.reflect.ऴइवम[] f٥٦٦٤;

    public static final आॻख़ऱ.ईॽॺड f٥٦٦٥;

    public final com.tongdaxing.erban.libcommon.ext.थछबॼ f٥٦٦٦ = new com.tongdaxing.erban.libcommon.ext.थछबॼ();

    public RecyclerView f٥٦٦٧;

    public final Object f٥٦٦٨;

    public SwipeRefreshLayout f٥٦٦٩;

    public final Object f٥٦٧٠;

    public int f٥٦٧١;

    public List f٥٦٧٢;

    static {
        kotlin.reflect.ऴइवम mutablePropertyReference1Impl = new MutablePropertyReference1Impl(VideoRoomOnlineDialog.class, "_delegate", "get_delegate()Lcom/dika/mobile/room/dialog/VideoRoomOnlineDialogDelegate;", 0);
        kotlin.jvm.internal.छऎएध.ओथऱछ.getClass();
        f٥٦٦٤ = new kotlin.reflect.ऴइवम[]{mutablePropertyReference1Impl};
        f٥٦٦٥ = new आॻख़ऱ.ईॽॺड();
    }

    public VideoRoomOnlineDialog() {
        C١٥٩٨ r0 = new C١٥٩٨(this, 0);
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.f٥٦٧٠ = kotlin.ॺटॸऎ.ओथऱछ(lazyThreadSafetyMode, r0);
        this.f٥٦٦٨ = kotlin.ॺटॸऎ.ओथऱछ(lazyThreadSafetyMode, new C١٥٩٨(this, 1));
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.Object, kotlin.ॿशऔठ] */
    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥١
    public final void onDestroyView() {
        m٥٣٦٢().setOnItemChildClickListener(null);
        m٥٣٦٢().setOnItemClickListener(null);
        m٥٣٦٢().getData().clear();
        ((HandlerC١٥٩٣) this.f٥٦٧٠.getValue()).removeCallbacksAndMessages((Object) null);
        super.onDestroyView();
    }

    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.Object, kotlin.ॿशऔठ] */
    public final void onGetVideoRoomMembersListResult(List list, int i) {
        this.f٥٦٧٢ = list;
        this.f٥٦٧١ = i;
        RecyclerView recyclerView = this.f٥٦٦٧;
        if (recyclerView != null ? recyclerView.isComputingLayout() : false) {
            ((HandlerC١٥٩٣) this.f٥٦٧٠.getValue()).sendEmptyMessage(0);
        } else {
            m٥٣٦٠();
        }
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemChildClickListener
    public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        if (view == null || view.getId() != R.id.b40 || AbstractC٢٤٤٠.m٨٣٤٨(m٥٣٦٢().getData()) || i < 0 || i >= m٥٣٦٢().getData().size() || ((IMChatRoomMember) m٥٣٦٢().getData().get(i)) == null) {
            return;
        }
        int i2 = CommonWebViewActivity.f٦٩٧٤;
        Context context = this.f٤١٩٣;
        Intrinsics.checkNotNullExpressionValue(context, "mContext");
        AbstractC٢٤٢٧.m٨٢٤٢(context, BaseUrl.getVipPrivilegeUrl());
        dismiss();
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
    public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        IMChatRoomMember iMChatRoomMember;
        if (AbstractC٢٤٤٠.m٨٣٤٨(m٥٣٦٢().getData()) || i < 0 || i >= m٥٣٦٢().getData().size() || (iMChatRoomMember = (IMChatRoomMember) m٥٣٦٢().getData().get(i)) == null) {
            return;
        }
        if (iMChatRoomMember.getItemType() != 0 && iMChatRoomMember.getItemType() != 1) {
            iMChatRoomMember = null;
        }
        if (iMChatRoomMember != null) {
            SVipDetailInfo svip = iMChatRoomMember.getSvip();
            if ((svip != null ? svip.getSvipLv() : 0) > 0) {
                SVipDetailInfo svip2 = iMChatRoomMember.getSvip();
                if (svip2 != null && svip2.isSvipAnonymousEnable()) {
                    Context context = this.f٤١٩٣;
                    SVipDetailInfo svip3 = iMChatRoomMember.getSvip();
                    C١٣٠٧.m٣٥٤٢(context.getString(R.string.svip_click_anonymous_user_tip, new Object[]{Integer.valueOf(svip3 != null ? svip3.getSvipLv() : 0)}), new Object[0]);
                    return;
                }
            }
            AbstractC٣٧٤٧ r4 = (AbstractC٣٧٤٧) this.f٥٦٦٦.ओथऱछ(this, f٥٦٦٤[0]);
            if (r4 != null) {
                r4.m١٠٧٠٣(Integer.parseInt(iMChatRoomMember.getAccount()));
            }
            dismiss();
        }
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter.RequestLoadMoreListener
    public final void onLoadMoreRequested() {
        int i;
        HomePartyUserListPresenter homePartyUserListPresenter = ((com.tongdaxing.erban.libcommon.base.षग़य़ख) this).ॿशऔठ.ओथऱछ();
        VideoRoomOnlineUserAdapter videoRoomOnlineUserAdapter = m٥٣٦٢();
        if (AbstractC٢٤٤٠.m٨٣٤٨(videoRoomOnlineUserAdapter.getData())) {
            i = 0;
        } else {
            int size = videoRoomOnlineUserAdapter.getData().size();
            if (videoRoomOnlineUserAdapter.f٤٤٠٣) {
                size--;
            }
            if (videoRoomOnlineUserAdapter.f٤٤٠٤) {
                size--;
            }
            if (videoRoomOnlineUserAdapter.f٤٤٠٥) {
                size--;
            }
            i = videoRoomOnlineUserAdapter.f٤٤٠٦ ? size - 1 : size;
        }
        homePartyUserListPresenter.getVideoRoomOnlineMembers(i);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥١
    public final void mo٦٣٠١() {
        SwipeRefreshLayout swipeRefreshLayout = this.f٥٦٦٩;
        if (swipeRefreshLayout != null) {
            swipeRefreshLayout.setRefreshing(true);
        }
        ((com.tongdaxing.erban.libcommon.base.षग़य़ख) this).ॿशऔठ.ओथऱछ().getVideoRoomOnlineMembers(0);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥١
    public final void mo٦١٤٥(Window window) {
        super.mo٦١٤٥(window);
        WindowManager.LayoutParams attributes = window.getAttributes();
        if (attributes != null) {
            attributes.dimAmount = 0.0f;
        }
    }

    public final void m٥٣٦٠() {
        List list = this.f٥٦٧٢;
        if (list == null || list.isEmpty()) {
            if (this.f٥٦٧١ != 0) {
                if (NetworkUtils.isNetworkStrictlyAvailable(this.f٤١٩٣)) {
                    m٥٣٦٢().loadMoreEnd(true);
                    return;
                } else {
                    m٥٣٦٢().loadMoreFail();
                    return;
                }
            }
            SwipeRefreshLayout swipeRefreshLayout = this.f٥٦٦٩;
            if (swipeRefreshLayout != null) {
                swipeRefreshLayout.setRefreshing(false);
            }
            m٥٣٦٢().setNewData(this.f٥٦٧٢);
            m٥٣٦٢().disableLoadMoreIfNotFullPage(this.f٥٦٦٧);
            return;
        }
        if (this.f٥٦٧١ == 0) {
            SwipeRefreshLayout swipeRefreshLayout2 = this.f٥٦٦٩;
            if (swipeRefreshLayout2 != null) {
                swipeRefreshLayout2.setRefreshing(false);
            }
            m٥٣٦٢().setNewData(this.f٥٦٧٢);
            m٥٣٦٢().disableLoadMoreIfNotFullPage(this.f٥٦٦٧);
            return;
        }
        VideoRoomOnlineUserAdapter videoRoomOnlineUserAdapter = m٥٣٦٢();
        List list2 = this.f٥٦٧٢;
        Intrinsics.ञड़ख़ॡ(list2);
        videoRoomOnlineUserAdapter.addData((Collection) list2);
        m٥٣٦٢().loadMoreComplete();
    }

    @Override // androidx.swiperefreshlayout.widget.InterfaceC٠٩٦٦
    public final void mo٨٨٤٣() {
        VideoRoomOnlineUserAdapter videoRoomOnlineUserAdapter = m٥٣٦٢();
        videoRoomOnlineUserAdapter.f٤٤٠٣ = false;
        videoRoomOnlineUserAdapter.f٤٤٠٦ = false;
        videoRoomOnlineUserAdapter.f٤٤٠٤ = false;
        videoRoomOnlineUserAdapter.f٤٤٠٥ = false;
        SwipeRefreshLayout swipeRefreshLayout = this.f٥٦٦٩;
        if (swipeRefreshLayout != null) {
            swipeRefreshLayout.setRefreshing(true);
        }
        ((com.tongdaxing.erban.libcommon.base.षग़य़ख) this).ॿशऔठ.ओथऱछ().getVideoRoomOnlineMembers(0);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.ॿशऔठ] */
    public final VideoRoomOnlineUserAdapter m٥٣٦٢() {
        return (VideoRoomOnlineUserAdapter) this.f٥٦٦٨.getValue();
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥١
    public final int mo٦٣٠٢() {
        return R.layout.me;
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥١
    public final void mo٦٣٠٣(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        final int i = 0;
        view.findViewById(R.id.i6).setOnClickListener(new View.OnClickListener(this) { // from class: com.dika.mobile.room.dialog.ऴइवम

            public final /* synthetic */ VideoRoomOnlineDialog f٥٨٤٩;

            {
                this.f٥٨٤٩ = this;
            }

            public final void onClick(View view2) {
                VideoRoomOnlineDialog videoRoomOnlineDialog = this.f٥٨٤٩;
                switch (i) {
                    case 0:
                        आॻख़ऱ.ईॽॺड r0 = VideoRoomOnlineDialog.f٥٦٦٥;
                        videoRoomOnlineDialog.dismiss();
                        break;
                    default:
                        आॻख़ऱ.ईॽॺड r1 = VideoRoomOnlineDialog.f٥٦٦٥;
                        videoRoomOnlineDialog.dismiss();
                        break;
                }
            }
        });
        final int i2 = 1;
        view.findViewById(R.id.a95).setOnClickListener(new View.OnClickListener(this) { // from class: com.dika.mobile.room.dialog.ऴइवम

            public final /* synthetic */ VideoRoomOnlineDialog f٥٨٤٩;

            {
                this.f٥٨٤٩ = this;
            }

            public final void onClick(View view2) {
                VideoRoomOnlineDialog videoRoomOnlineDialog = this.f٥٨٤٩;
                switch (i2) {
                    case 0:
                        आॻख़ऱ.ईॽॺड r0 = VideoRoomOnlineDialog.f٥٦٦٥;
                        videoRoomOnlineDialog.dismiss();
                        break;
                    default:
                        आॻख़ऱ.ईॽॺड r1 = VideoRoomOnlineDialog.f٥٦٦٥;
                        videoRoomOnlineDialog.dismiss();
                        break;
                }
            }
        });
        SwipeRefreshLayout swipeRefreshLayoutFindViewById = view.findViewById(R.id.ay3);
        swipeRefreshLayoutFindViewById.setOnRefreshListener(this);
        swipeRefreshLayoutFindViewById.setColorSchemeResources(R.color.black);
        this.f٥٦٦٩ = swipeRefreshLayoutFindViewById;
        RecyclerView recyclerViewFindViewById = view.findViewById(R.id.atc);
        AbstractC٠٨٥٩ itemAnimator = recyclerViewFindViewById.getItemAnimator();
        C٠٨١٥ r4 = itemAnimator instanceof C٠٨١٥ ? (C٠٨١٥) itemAnimator : null;
        if (r4 != null) {
            r4.f٢٠٧٣ = false;
        }
        recyclerViewFindViewById.setLayoutManager(new LinearLayoutManager());
        recyclerViewFindViewById.setAdapter(m٥٣٦٢());
        recyclerViewFindViewById.setHasFixedSize(true);
        this.f٥٦٦٧ = recyclerViewFindViewById;
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥١
    public final int mo٦٣٠٤() {
        return R.style.a3s;
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥١
    public final boolean mo٦١٥٦() {
        return true;
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥١
    public final int mo٦١٥٨() {
        return 80;
    }
}