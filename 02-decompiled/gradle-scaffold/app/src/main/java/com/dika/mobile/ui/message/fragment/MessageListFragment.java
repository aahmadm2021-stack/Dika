package com.dika.mobile.ui.message.fragment;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.lifecycle.AbstractC٠٧٢٣;
import androidx.lifecycle.C٠٧٣١;
import androidx.lifecycle.InterfaceC٠٧٢٠;
import androidx.recyclerview.widget.AbstractC٠٨٥٩;
import androidx.recyclerview.widget.C٠٨١٥;
import androidx.recyclerview.widget.RecyclerView;
import androidx.room.coroutines.C٠٨٧٠;
import androidx.work.impl.C١١٠٤;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥;
import com.dika.mobile.presenter.message.PrivateChatListPresenter;
import com.dika.mobile.presenter.message.PrivateChatListView;
import com.dika.mobile.room.dialog.C١٥٩٥;
import com.dika.mobile.room.layoutmanager.NoBugLinearLayoutManager;
import com.dika.mobile.ui.message.activity.MessageSettingActivity;
import com.dika.mobile.ui.message.adapter.PrivateChatListAdapter;
import com.dika.mobile.ui.widget.theme.ThemeView;
import com.netease.nim.uikit.NimUIKit;
import com.netease.nim.uikit.common.badger.Badger;
import com.netease.nim.uikit.common.ui.dialog.CustomAlertDialog;
import com.netease.nimlib.sdk.NIMClient;
import com.netease.nimlib.sdk.StatusCode;
import com.netease.nimlib.sdk.auth.LoginInfo;
import com.netease.nimlib.sdk.msg.MsgService;
import com.netease.nimlib.sdk.msg.MsgServiceObserve;
import com.netease.nimlib.sdk.msg.constant.SessionTypeEnum;
import com.netease.nimlib.sdk.msg.model.RecentContact;
import com.tongdaxing.erban.databinding.FragmentNimRecentContactsBinding;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.R;
import com.tongdaxing.xchat_core.auth.AccountInfo;
import com.tongdaxing.xchat_core.auth.IAuthClient;
import com.tongdaxing.xchat_core.im.login.INetEaseLoginClient;
import com.tongdaxing.xchat_core.im.login.INetEaseLoginCore;
import com.tongdaxing.xchat_core.nim.cache.FriendDataCache;
import com.tongdaxing.xchat_core.nim.uinfo.UserInfoHelper;
import com.tongdaxing.xchat_core.nim.uinfo.UserInfoObservable;
import com.tongdaxing.xchat_framework.coremanager.CoreEvent;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ॺटॸऎ;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.आऔङफ;
import kotlinx.coroutines.पखऊय;

@CreatePresenter(PrivateChatListPresenter.class)
@Metadata
public final class MessageListFragment extends AbstractKeyEventCallbackC١٤٤٥<PrivateChatListView, PrivateChatListPresenter> implements PrivateChatListView, BaseQuickAdapter.OnItemClickListener, UserInfoObservable.UserInfoObserver, BaseQuickAdapter.OnItemLongClickListener {

    public final C١٧٠٠ f٦٨٨٩;

    public final C١٧٠٠ f٦٨٩٠;

    public final C١٧٠١ f٦٨٩١;

    public final C١٧٠٦ f٦٨٩٢;

    public final C١٧٠٠ f٦٨٩٣;

    public final Object f٦٨٩٤;

    public FragmentNimRecentContactsBinding f٦٨٩٥;

    public boolean f٦٨٩٦;

    public final Object f٦٨٩٧;

    public MessageListFragment() {
        C١٥٩٥ r0 = new C١٥٩٥(10);
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.f٦٨٩٤ = ॺटॸऎ.ओथऱछ(lazyThreadSafetyMode, r0);
        this.f٦٨٩٧ = ॺटॸऎ.ओथऱछ(lazyThreadSafetyMode, new C٠٨٧٠(this, 12));
        this.f٦٨٩٢ = new C١٧٠٦(0);
        this.f٦٨٩٣ = new C١٧٠٠(this, 0);
        this.f٦٨٩٠ = new C١٧٠٠(this, 1);
        this.f٦٨٩١ = new C١٧٠١(this);
        this.f٦٨٨٩ = new C١٧٠٠(this, 2);
    }

    @Override // com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥
    public final View createRootView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        FragmentNimRecentContactsBinding fragmentNimRecentContactsBindingInflate = FragmentNimRecentContactsBinding.inflate(layoutInflater, viewGroup, false);
        this.f٦٨٩٥ = fragmentNimRecentContactsBindingInflate;
        View root = fragmentNimRecentContactsBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥
    public final int getRootLayoutId() {
        return R.layout.gz;
    }

    public final void initiate() {
        AppCompatImageView appCompatImageView;
        AppCompatImageView appCompatImageView2;
        RecyclerView recyclerView;
        FragmentNimRecentContactsBinding fragmentNimRecentContactsBinding = this.f٦٨٩٥;
        if (fragmentNimRecentContactsBinding != null && (recyclerView = fragmentNimRecentContactsBinding.recyclerView) != null) {
            Context context = this.mContext;
            Intrinsics.checkNotNullExpressionValue(context, "mContext");
            recyclerView.setLayoutManager(new NoBugLinearLayoutManager(context, 1));
            AbstractC٠٨٥٩ itemAnimator = recyclerView.getItemAnimator();
            C٠٨١٥ r2 = itemAnimator instanceof C٠٨١٥ ? (C٠٨١٥) itemAnimator : null;
            if (r2 != null) {
                r2.f٢٠٧٣ = false;
            }
            recyclerView.setHasFixedSize(true);
            recyclerView.setAdapter(m٦٤٥٧());
        }
        if (!this.f٦٨٩٦) {
            FragmentNimRecentContactsBinding fragmentNimRecentContactsBinding2 = this.f٦٨٩٥;
            if (fragmentNimRecentContactsBinding2 != null && (appCompatImageView2 = fragmentNimRecentContactsBinding2.ivMsgClean) != null) {
                final int i = 0;
                appCompatImageView2.setOnClickListener(new View.OnClickListener(this) { // from class: com.dika.mobile.ui.message.fragment.ओथऱछ

                    public final /* synthetic */ MessageListFragment f٦٩١٣;

                    {
                        this.f٦٩١٣ = this;
                    }

                    public final void onClick(View view) throws IllegalStateException {
                        switch (i) {
                            case 0:
                                UserInfoObservable.UserInfoObserver userInfoObserver = this.f٦٩١٣;
                                userInfoObserver.getDialogManager().ऍरछय(userInfoObserver.getString(R.string.message_clear_all), true, new C١١٠٤(userInfoObserver, 28));
                                break;
                            default:
                                UserInfoObservable.UserInfoObserver userInfoObserver2 = this.f٦٩١٣;
                                userInfoObserver2.startActivity(new Intent(userInfoObserver2.getContext(), MessageSettingActivity.class));
                                break;
                        }
                    }
                });
            }
            FragmentNimRecentContactsBinding fragmentNimRecentContactsBinding3 = this.f٦٨٩٥;
            if (fragmentNimRecentContactsBinding3 != null && (appCompatImageView = fragmentNimRecentContactsBinding3.ivMsgSet) != null) {
                final int i2 = 1;
                appCompatImageView.setOnClickListener(new View.OnClickListener(this) { // from class: com.dika.mobile.ui.message.fragment.ओथऱछ

                    public final /* synthetic */ MessageListFragment f٦٩١٣;

                    {
                        this.f٦٩١٣ = this;
                    }

                    public final void onClick(View view) throws IllegalStateException {
                        switch (i2) {
                            case 0:
                                UserInfoObservable.UserInfoObserver userInfoObserver = this.f٦٩١٣;
                                userInfoObserver.getDialogManager().ऍरछय(userInfoObserver.getString(R.string.message_clear_all), true, new C١١٠٤(userInfoObserver, 28));
                                break;
                            default:
                                UserInfoObservable.UserInfoObserver userInfoObserver2 = this.f٦٩١٣;
                                userInfoObserver2.startActivity(new Intent(userInfoObserver2.getContext(), MessageSettingActivity.class));
                                break;
                        }
                    }
                });
            }
            m٦٤٥٧().setOnItemLongClickListener(this);
            m٦٤٥٧().setOnItemClickListener(this);
        }
        registerObservers(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.dika.mobile.presenter.message.PrivateChatListView
    public final void onCheckBlacklist(boolean z, RecentContact recentContact) {
        if (z) {
            toast(getString(R.string.already_on_blacklist));
        } else if (recentContact != null) {
            m٦٤٥٤(recentContact);
        }
    }

    @Override // com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥
    public final void onDestroyView() {
        this.f٦٨٩٥ = null;
        registerObservers(false);
        super.onDestroyView();
    }

    public final void onFindViews() {
        ThemeView themeView;
        super.onFindViews();
        FragmentNimRecentContactsBinding fragmentNimRecentContactsBinding = this.f٦٨٩٥;
        if (fragmentNimRecentContactsBinding == null || (themeView = fragmentNimRecentContactsBinding.themeHead) == null) {
            return;
        }
        themeView.setPreview(this.f٦٨٩٦);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void onHiddenChanged(boolean z) throws IllegalStateException {
        super/*androidx.fragment.app.Fragment*/.onHiddenChanged(z);
        if (z) {
            return;
        }
        m٦٤٥٥();
    }

    @CoreEvent(coreClientClass = INetEaseLoginClient.class)
    public final void onImLoginSuccess(LoginInfo loginInfo) throws IllegalStateException {
        m٦٤٥٥();
    }

    @Override // com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥
    public final void onInitArguments(Bundle bundle) {
        this.f٦٨٩٦ = bundle != null ? bundle.getBoolean("IS_PREVIEW", false) : false;
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
    public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        RecentContact recentContact;
        List<RecentContact> data = m٦٤٥٧().getData();
        Intrinsics.ञड़ख़ॡ(data);
        if (data.isEmpty() || i < 0 || i >= data.size()) {
            data = null;
        }
        if (data == null || (recentContact = (RecentContact) data.get(i)) == null) {
            return;
        }
        m٦٤٥٤(recentContact);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemLongClickListener
    public final boolean onItemLongClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        final RecentContact recentContact;
        List<RecentContact> data = m٦٤٥٧().getData();
        Intrinsics.ञड़ख़ॡ(data);
        if (data.isEmpty() || i < 0 || i >= data.size()) {
            data = null;
        }
        if (data == null || (recentContact = (RecentContact) data.get(i)) == null) {
            return false;
        }
        CustomAlertDialog customAlertDialog = new CustomAlertDialog(this.mContext);
        customAlertDialog.setTitle(UserInfoHelper.getUserTitleName(recentContact.getContactId(), recentContact.getSessionType()));
        customAlertDialog.addItem(getString(R.string.main_msg_list_delete_chatting), new C١٧٠٥(this, i, recentContact));
        customAlertDialog.addItem(getString((recentContact.getTag() & 1) == 1 ? R.string.main_msg_list_clear_sticky_on_top : R.string.main_msg_list_sticky_on_top), new CustomAlertDialog.onSeparateItemClickListener() { // from class: com.dika.mobile.ui.message.fragment.ञड़ख़ॡ
            public final void onClick() throws IllegalStateException, IllegalArgumentException {
                MessageListFragment messageListFragment = this.f٦٩١٤;
                RecentContact recentContact2 = recentContact;
                if ((recentContact2.getTag() & 1) == 1) {
                    recentContact2.setTag(recentContact2.getTag() & (-2));
                } else {
                    recentContact2.setTag(recentContact2.getTag() | 1);
                }
                ((MsgService) NIMClient.getService(MsgService.class)).updateRecent(recentContact2);
                messageListFragment.refreshMessages(false);
            }
        });
        customAlertDialog.show();
        return false;
    }

    @Override // com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥
    public final void onLazyLoadData() throws IllegalStateException {
        super.onLazyLoadData();
        m٦٤٥٥();
    }

    @CoreEvent(coreClientClass = IAuthClient.class)
    public final void onLogin(AccountInfo accountInfo) throws IllegalStateException {
        m٦٤٥٥();
    }

    public final void onUserInfoChanged(List list) throws IllegalStateException, IllegalArgumentException {
        refreshMessages(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void refreshMessages(boolean z) throws IllegalStateException, IllegalArgumentException {
        ArrayList arrayList = m٦٤٥٦();
        if (!arrayList.isEmpty()) {
            Collections.sort(arrayList, this.f٦٨٩٢);
        }
        m٦٤٥٧().setNewData(m٦٤٥٦());
        ArrayList arrayList2 = m٦٤٥٦();
        if (arrayList2 == null || arrayList2.isEmpty()) {
            showNoData(R.mipmap.icon_list_empty, getString(R.string.no_recent_message));
        } else {
            hideStatus();
        }
        if (z) {
            Iterator it = m٦٤٥٦().iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            int unreadCount = 0;
            while (it.hasNext()) {
                Object next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                unreadCount += ((RecentContact) next).getUnreadCount();
            }
            Badger.updateBadgerCount(unreadCount);
        }
    }

    public final void registerObservers(boolean z) {
        if (z) {
            CoreManager.addClient(this);
        } else {
            CoreManager.removeClient(this);
        }
        MsgServiceObserve msgServiceObserve = (MsgServiceObserve) NIMClient.getService(MsgServiceObserve.class);
        msgServiceObserve.observeRecentContact(this.f٦٨٨٩, z);
        msgServiceObserve.observeMsgStatus(this.f٦٨٩٣, z);
        msgServiceObserve.observeRecentContactDeleted(this.f٦٨٩٠, z);
        FriendDataCache.getInstance().registerFriendDataChangedObserver(this.f٦٨٩١, z);
        if (z) {
            UserInfoHelper.registerObserver(this);
        } else {
            UserInfoHelper.unregisterObserver(this);
        }
    }

    public final void m٦٤٥٤(RecentContact recentContact) {
        if (recentContact.getSessionType() == SessionTypeEnum.Team) {
            Context context = this.mContext;
            Intrinsics.checkNotNullExpressionValue(context, "mContext");
            NimUIKit.startTeamSession(context, recentContact.getContactId());
        } else if (recentContact.getSessionType() == SessionTypeEnum.P2P) {
            Context context2 = this.mContext;
            Intrinsics.checkNotNullExpressionValue(context2, "mContext");
            NimUIKit.startP2PSession(context2, recentContact.getContactId());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void m٦٤٥٥() throws IllegalStateException {
        if (m٦٤٥٦().isEmpty()) {
            showLoading(0, 0);
            AccountInfo currentAccountInfo = DemoCache.readCurrentAccountInfo();
            Intrinsics.checkNotNullExpressionValue(currentAccountInfo, "readCurrentAccountInfo(...)");
            if (NIMClient.getStatus() != StatusCode.LOGINED || !Intrinsics.ओथऱछ(NIMClient.getCurrentAccount(), String.valueOf(currentAccountInfo.getUid()))) {
                CoreManager.getCore(INetEaseLoginCore.class).login(String.valueOf(currentAccountInfo.getUid()), String.valueOf(currentAccountInfo.getNetEaseToken()));
                return;
            }
            InterfaceC٠٧٢٠ viewLifecycleOwner = getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            C٠٧٣١ r0 = AbstractC٠٧٢٣.m٢٢١٤(viewLifecycleOwner);
            यअईओ.इॡॵग r1 = आऔङफ.ओथऱछ;
            पखऊय.ॿऋओह(r0, यअईओ.ॺलऎऑ.ॿशऔठ, (CoroutineStart) null, new MessageListFragment$requestMessages$1(this, null), 2);
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.ॿशऔठ] */
    public final ArrayList m٦٤٥٦() {
        return (ArrayList) this.f٦٨٩٤.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.ॿशऔठ] */
    public final PrivateChatListAdapter m٦٤٥٧() {
        return (PrivateChatListAdapter) this.f٦٨٩٧.getValue();
    }
}