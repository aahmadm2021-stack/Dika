package com.dika.mobile.room.avroom.activity;

import com.dika.mobile.R;

import android.os.Bundle;
import android.view.View;
import com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣;
import com.dika.mobile.room.avroom.activity.RoomSettingsByAudienceActivity;
import com.hi.dhl.binding.databind.ओथऱछ;
import com.tongdaxing.erban.databinding.ActivityRoomSettingsByAudienceBinding;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.bean.room.settings.AudienceRoomConfig;
import com.tongdaxing.xchat_core.bean.room.settings.IAudienceRoomCoreClient;
import com.tongdaxing.xchat_core.manager.config.AudienceConfigManager;
import com.tongdaxing.xchat_core.room.presenter.RoomSettingsPresenter;
import com.tongdaxing.xchat_core.room.view.IRoomSettingView;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.statistic.FirebaseStatisticManager;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.छऎएध;
import kotlin.reflect.ऴइवम;
import kotlin.ॺटॸऎ;
import p١٥٥.C٣١٩٣;
import ऱॠटऄ.ॺलऎऑ;

@CreatePresenter(RoomSettingsPresenter.class)
@Metadata
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Co-Host / Slave / Audience View
 * Detected Roles: Room Slave / Co-Host / Audience Perspective
 * Self / Owner View Signals: settings
 */
public final class RoomSettingsByAudienceActivity extends AbstractViewOnClickListenerC١٤٤٣ implements IRoomSettingView {

    public static final ॺलऎऑ f٤٣٣٧;

    public static final /* synthetic */ ऴइवम[] f٤٣٣٨;

    public final Object f٤٣٣٩ = ॺटॸऎ.ओथऱछ(LazyThreadSafetyMode.NONE, new C٣١٩٣(21));

    public final ओथऱछ f٤٣٤٠ = new ओथऱछ(this, R.layout.bi);

    static {
        ऴइवम propertyReference1Impl = new PropertyReference1Impl(RoomSettingsByAudienceActivity.class, "_binding", "get_binding()Lcom/tongdaxing/erban/databinding/ActivityRoomSettingsByAudienceBinding;", 0);
        छऎएध.ओथऱछ.getClass();
        f٤٣٣٨ = new ऴइवम[]{propertyReference1Impl};
        f٤٣٣٧ = new ॺलऎऑ(29);
    }

    @Override // com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        back(m٤١٩٨().toolbar);
        m٤١٩٨().setAudienceConfig(m٤١٩٦());
        final int i = 0;
        m٤١٩٨().sbAllNotices.setOnClickListener(new View.OnClickListener(this) { // from class: भॻओम.ॺटॸऎ

            public final /* synthetic */ RoomSettingsByAudienceActivity f١٢٦٢٧;

            {
                this.f١٢٦٢٧ = this;
            }

            public final void onClick(View view) {
                RoomSettingsByAudienceActivity roomSettingsByAudienceActivity = this.f١٢٦٢٧;
                switch (i) {
                    case 0:
                        ॺलऎऑ r1 = RoomSettingsByAudienceActivity.f٤٣٣٧;
                        roomSettingsByAudienceActivity.m٤١٩٦().allNoticeChanged(roomSettingsByAudienceActivity.m٤١٩٨().sbAllNotices.isChecked());
                        roomSettingsByAudienceActivity.m٤١٩٨().setAudienceConfig(roomSettingsByAudienceActivity.m٤١٩٦());
                        CoreManager.notifyClients(IAudienceRoomCoreClient.class, "onAllNoticeChange", new Object[]{Boolean.valueOf(roomSettingsByAudienceActivity.m٤١٩٨().sbAllNotices.isChecked())});
                        break;
                    case 1:
                        ॺलऎऑ r4 = RoomSettingsByAudienceActivity.f٤٣٣٧;
                        boolean zIsChecked = roomSettingsByAudienceActivity.m٤١٩٨().sbCoinReturnNotice.isChecked();
                        roomSettingsByAudienceActivity.m٤١٩٦().setCoinReturnNotice(zIsChecked);
                        roomSettingsByAudienceActivity.m٤١٩٧("click_lucky_gift_notifications", zIsChecked);
                        break;
                    case 2:
                        ॺलऎऑ r5 = RoomSettingsByAudienceActivity.f٤٣٣٧;
                        boolean zIsChecked2 = roomSettingsByAudienceActivity.m٤١٩٨().sbGiftAnnouncement.isChecked();
                        roomSettingsByAudienceActivity.m٤١٩٦().setGiftAnnouncementNotice(zIsChecked2);
                        roomSettingsByAudienceActivity.m٤١٩٧("click_gift_announcement", zIsChecked2);
                        break;
                    case 3:
                        ॺलऎऑ r6 = RoomSettingsByAudienceActivity.f٤٣٣٧;
                        boolean zIsChecked3 = roomSettingsByAudienceActivity.m٤١٩٨().sbRoomEntryInformation.isChecked();
                        roomSettingsByAudienceActivity.m٤١٩٦().setRoomEntryInformationNotice(zIsChecked3);
                        roomSettingsByAudienceActivity.m٤١٩٧("click_room_entry_information", zIsChecked3);
                        break;
                    case 4:
                        ॺलऎऑ r2 = RoomSettingsByAudienceActivity.f٤٣٣٧;
                        boolean zIsChecked4 = roomSettingsByAudienceActivity.m٤١٩٨().sbGiftEffect.isChecked();
                        roomSettingsByAudienceActivity.m٤١٩٦().setGiftEffectNotice(zIsChecked4);
                        roomSettingsByAudienceActivity.m٤١٩٧("click_gift_special_effects", zIsChecked4);
                        CoreManager.notifyClients(IAudienceRoomCoreClient.class, "onGiftEffectNoticeChange", new Object[]{Boolean.valueOf(zIsChecked4)});
                        break;
                    default:
                        ॺलऎऑ r7 = RoomSettingsByAudienceActivity.f٤٣٣٧;
                        boolean zIsChecked5 = roomSettingsByAudienceActivity.m٤١٩٨().sbPublicScreenNews.isChecked();
                        roomSettingsByAudienceActivity.m٤١٩٦().setPublicScreenNewsNotice(zIsChecked5);
                        roomSettingsByAudienceActivity.m٤١٩٧("click_game_notifications", zIsChecked5);
                        break;
                }
            }
        });
        final int i2 = 1;
        m٤١٩٨().sbCoinReturnNotice.setOnClickListener(new View.OnClickListener(this) { // from class: भॻओम.ॺटॸऎ

            public final /* synthetic */ RoomSettingsByAudienceActivity f١٢٦٢٧;

            {
                this.f١٢٦٢٧ = this;
            }

            public final void onClick(View view) {
                RoomSettingsByAudienceActivity roomSettingsByAudienceActivity = this.f١٢٦٢٧;
                switch (i2) {
                    case 0:
                        ॺलऎऑ r1 = RoomSettingsByAudienceActivity.f٤٣٣٧;
                        roomSettingsByAudienceActivity.m٤١٩٦().allNoticeChanged(roomSettingsByAudienceActivity.m٤١٩٨().sbAllNotices.isChecked());
                        roomSettingsByAudienceActivity.m٤١٩٨().setAudienceConfig(roomSettingsByAudienceActivity.m٤١٩٦());
                        CoreManager.notifyClients(IAudienceRoomCoreClient.class, "onAllNoticeChange", new Object[]{Boolean.valueOf(roomSettingsByAudienceActivity.m٤١٩٨().sbAllNotices.isChecked())});
                        break;
                    case 1:
                        ॺलऎऑ r4 = RoomSettingsByAudienceActivity.f٤٣٣٧;
                        boolean zIsChecked = roomSettingsByAudienceActivity.m٤١٩٨().sbCoinReturnNotice.isChecked();
                        roomSettingsByAudienceActivity.m٤١٩٦().setCoinReturnNotice(zIsChecked);
                        roomSettingsByAudienceActivity.m٤١٩٧("click_lucky_gift_notifications", zIsChecked);
                        break;
                    case 2:
                        ॺलऎऑ r5 = RoomSettingsByAudienceActivity.f٤٣٣٧;
                        boolean zIsChecked2 = roomSettingsByAudienceActivity.m٤١٩٨().sbGiftAnnouncement.isChecked();
                        roomSettingsByAudienceActivity.m٤١٩٦().setGiftAnnouncementNotice(zIsChecked2);
                        roomSettingsByAudienceActivity.m٤١٩٧("click_gift_announcement", zIsChecked2);
                        break;
                    case 3:
                        ॺलऎऑ r6 = RoomSettingsByAudienceActivity.f٤٣٣٧;
                        boolean zIsChecked3 = roomSettingsByAudienceActivity.m٤١٩٨().sbRoomEntryInformation.isChecked();
                        roomSettingsByAudienceActivity.m٤١٩٦().setRoomEntryInformationNotice(zIsChecked3);
                        roomSettingsByAudienceActivity.m٤١٩٧("click_room_entry_information", zIsChecked3);
                        break;
                    case 4:
                        ॺलऎऑ r2 = RoomSettingsByAudienceActivity.f٤٣٣٧;
                        boolean zIsChecked4 = roomSettingsByAudienceActivity.m٤١٩٨().sbGiftEffect.isChecked();
                        roomSettingsByAudienceActivity.m٤١٩٦().setGiftEffectNotice(zIsChecked4);
                        roomSettingsByAudienceActivity.m٤١٩٧("click_gift_special_effects", zIsChecked4);
                        CoreManager.notifyClients(IAudienceRoomCoreClient.class, "onGiftEffectNoticeChange", new Object[]{Boolean.valueOf(zIsChecked4)});
                        break;
                    default:
                        ॺलऎऑ r7 = RoomSettingsByAudienceActivity.f٤٣٣٧;
                        boolean zIsChecked5 = roomSettingsByAudienceActivity.m٤١٩٨().sbPublicScreenNews.isChecked();
                        roomSettingsByAudienceActivity.m٤١٩٦().setPublicScreenNewsNotice(zIsChecked5);
                        roomSettingsByAudienceActivity.m٤١٩٧("click_game_notifications", zIsChecked5);
                        break;
                }
            }
        });
        final int i3 = 2;
        m٤١٩٨().sbGiftAnnouncement.setOnClickListener(new View.OnClickListener(this) { // from class: भॻओम.ॺटॸऎ

            public final /* synthetic */ RoomSettingsByAudienceActivity f١٢٦٢٧;

            {
                this.f١٢٦٢٧ = this;
            }

            public final void onClick(View view) {
                RoomSettingsByAudienceActivity roomSettingsByAudienceActivity = this.f١٢٦٢٧;
                switch (i3) {
                    case 0:
                        ॺलऎऑ r1 = RoomSettingsByAudienceActivity.f٤٣٣٧;
                        roomSettingsByAudienceActivity.m٤١٩٦().allNoticeChanged(roomSettingsByAudienceActivity.m٤١٩٨().sbAllNotices.isChecked());
                        roomSettingsByAudienceActivity.m٤١٩٨().setAudienceConfig(roomSettingsByAudienceActivity.m٤١٩٦());
                        CoreManager.notifyClients(IAudienceRoomCoreClient.class, "onAllNoticeChange", new Object[]{Boolean.valueOf(roomSettingsByAudienceActivity.m٤١٩٨().sbAllNotices.isChecked())});
                        break;
                    case 1:
                        ॺलऎऑ r4 = RoomSettingsByAudienceActivity.f٤٣٣٧;
                        boolean zIsChecked = roomSettingsByAudienceActivity.m٤١٩٨().sbCoinReturnNotice.isChecked();
                        roomSettingsByAudienceActivity.m٤١٩٦().setCoinReturnNotice(zIsChecked);
                        roomSettingsByAudienceActivity.m٤١٩٧("click_lucky_gift_notifications", zIsChecked);
                        break;
                    case 2:
                        ॺलऎऑ r5 = RoomSettingsByAudienceActivity.f٤٣٣٧;
                        boolean zIsChecked2 = roomSettingsByAudienceActivity.m٤١٩٨().sbGiftAnnouncement.isChecked();
                        roomSettingsByAudienceActivity.m٤١٩٦().setGiftAnnouncementNotice(zIsChecked2);
                        roomSettingsByAudienceActivity.m٤١٩٧("click_gift_announcement", zIsChecked2);
                        break;
                    case 3:
                        ॺलऎऑ r6 = RoomSettingsByAudienceActivity.f٤٣٣٧;
                        boolean zIsChecked3 = roomSettingsByAudienceActivity.m٤١٩٨().sbRoomEntryInformation.isChecked();
                        roomSettingsByAudienceActivity.m٤١٩٦().setRoomEntryInformationNotice(zIsChecked3);
                        roomSettingsByAudienceActivity.m٤١٩٧("click_room_entry_information", zIsChecked3);
                        break;
                    case 4:
                        ॺलऎऑ r2 = RoomSettingsByAudienceActivity.f٤٣٣٧;
                        boolean zIsChecked4 = roomSettingsByAudienceActivity.m٤١٩٨().sbGiftEffect.isChecked();
                        roomSettingsByAudienceActivity.m٤١٩٦().setGiftEffectNotice(zIsChecked4);
                        roomSettingsByAudienceActivity.m٤١٩٧("click_gift_special_effects", zIsChecked4);
                        CoreManager.notifyClients(IAudienceRoomCoreClient.class, "onGiftEffectNoticeChange", new Object[]{Boolean.valueOf(zIsChecked4)});
                        break;
                    default:
                        ॺलऎऑ r7 = RoomSettingsByAudienceActivity.f٤٣٣٧;
                        boolean zIsChecked5 = roomSettingsByAudienceActivity.m٤١٩٨().sbPublicScreenNews.isChecked();
                        roomSettingsByAudienceActivity.m٤١٩٦().setPublicScreenNewsNotice(zIsChecked5);
                        roomSettingsByAudienceActivity.m٤١٩٧("click_game_notifications", zIsChecked5);
                        break;
                }
            }
        });
        final int i4 = 3;
        m٤١٩٨().sbRoomEntryInformation.setOnClickListener(new View.OnClickListener(this) { // from class: भॻओम.ॺटॸऎ

            public final /* synthetic */ RoomSettingsByAudienceActivity f١٢٦٢٧;

            {
                this.f١٢٦٢٧ = this;
            }

            public final void onClick(View view) {
                RoomSettingsByAudienceActivity roomSettingsByAudienceActivity = this.f١٢٦٢٧;
                switch (i4) {
                    case 0:
                        ॺलऎऑ r1 = RoomSettingsByAudienceActivity.f٤٣٣٧;
                        roomSettingsByAudienceActivity.m٤١٩٦().allNoticeChanged(roomSettingsByAudienceActivity.m٤١٩٨().sbAllNotices.isChecked());
                        roomSettingsByAudienceActivity.m٤١٩٨().setAudienceConfig(roomSettingsByAudienceActivity.m٤١٩٦());
                        CoreManager.notifyClients(IAudienceRoomCoreClient.class, "onAllNoticeChange", new Object[]{Boolean.valueOf(roomSettingsByAudienceActivity.m٤١٩٨().sbAllNotices.isChecked())});
                        break;
                    case 1:
                        ॺलऎऑ r4 = RoomSettingsByAudienceActivity.f٤٣٣٧;
                        boolean zIsChecked = roomSettingsByAudienceActivity.m٤١٩٨().sbCoinReturnNotice.isChecked();
                        roomSettingsByAudienceActivity.m٤١٩٦().setCoinReturnNotice(zIsChecked);
                        roomSettingsByAudienceActivity.m٤١٩٧("click_lucky_gift_notifications", zIsChecked);
                        break;
                    case 2:
                        ॺलऎऑ r5 = RoomSettingsByAudienceActivity.f٤٣٣٧;
                        boolean zIsChecked2 = roomSettingsByAudienceActivity.m٤١٩٨().sbGiftAnnouncement.isChecked();
                        roomSettingsByAudienceActivity.m٤١٩٦().setGiftAnnouncementNotice(zIsChecked2);
                        roomSettingsByAudienceActivity.m٤١٩٧("click_gift_announcement", zIsChecked2);
                        break;
                    case 3:
                        ॺलऎऑ r6 = RoomSettingsByAudienceActivity.f٤٣٣٧;
                        boolean zIsChecked3 = roomSettingsByAudienceActivity.m٤١٩٨().sbRoomEntryInformation.isChecked();
                        roomSettingsByAudienceActivity.m٤١٩٦().setRoomEntryInformationNotice(zIsChecked3);
                        roomSettingsByAudienceActivity.m٤١٩٧("click_room_entry_information", zIsChecked3);
                        break;
                    case 4:
                        ॺलऎऑ r2 = RoomSettingsByAudienceActivity.f٤٣٣٧;
                        boolean zIsChecked4 = roomSettingsByAudienceActivity.m٤١٩٨().sbGiftEffect.isChecked();
                        roomSettingsByAudienceActivity.m٤١٩٦().setGiftEffectNotice(zIsChecked4);
                        roomSettingsByAudienceActivity.m٤١٩٧("click_gift_special_effects", zIsChecked4);
                        CoreManager.notifyClients(IAudienceRoomCoreClient.class, "onGiftEffectNoticeChange", new Object[]{Boolean.valueOf(zIsChecked4)});
                        break;
                    default:
                        ॺलऎऑ r7 = RoomSettingsByAudienceActivity.f٤٣٣٧;
                        boolean zIsChecked5 = roomSettingsByAudienceActivity.m٤١٩٨().sbPublicScreenNews.isChecked();
                        roomSettingsByAudienceActivity.m٤١٩٦().setPublicScreenNewsNotice(zIsChecked5);
                        roomSettingsByAudienceActivity.m٤١٩٧("click_game_notifications", zIsChecked5);
                        break;
                }
            }
        });
        final int i5 = 4;
        m٤١٩٨().sbGiftEffect.setOnClickListener(new View.OnClickListener(this) { // from class: भॻओम.ॺटॸऎ

            public final /* synthetic */ RoomSettingsByAudienceActivity f١٢٦٢٧;

            {
                this.f١٢٦٢٧ = this;
            }

            public final void onClick(View view) {
                RoomSettingsByAudienceActivity roomSettingsByAudienceActivity = this.f١٢٦٢٧;
                switch (i5) {
                    case 0:
                        ॺलऎऑ r1 = RoomSettingsByAudienceActivity.f٤٣٣٧;
                        roomSettingsByAudienceActivity.m٤١٩٦().allNoticeChanged(roomSettingsByAudienceActivity.m٤١٩٨().sbAllNotices.isChecked());
                        roomSettingsByAudienceActivity.m٤١٩٨().setAudienceConfig(roomSettingsByAudienceActivity.m٤١٩٦());
                        CoreManager.notifyClients(IAudienceRoomCoreClient.class, "onAllNoticeChange", new Object[]{Boolean.valueOf(roomSettingsByAudienceActivity.m٤١٩٨().sbAllNotices.isChecked())});
                        break;
                    case 1:
                        ॺलऎऑ r4 = RoomSettingsByAudienceActivity.f٤٣٣٧;
                        boolean zIsChecked = roomSettingsByAudienceActivity.m٤١٩٨().sbCoinReturnNotice.isChecked();
                        roomSettingsByAudienceActivity.m٤١٩٦().setCoinReturnNotice(zIsChecked);
                        roomSettingsByAudienceActivity.m٤١٩٧("click_lucky_gift_notifications", zIsChecked);
                        break;
                    case 2:
                        ॺलऎऑ r5 = RoomSettingsByAudienceActivity.f٤٣٣٧;
                        boolean zIsChecked2 = roomSettingsByAudienceActivity.m٤١٩٨().sbGiftAnnouncement.isChecked();
                        roomSettingsByAudienceActivity.m٤١٩٦().setGiftAnnouncementNotice(zIsChecked2);
                        roomSettingsByAudienceActivity.m٤١٩٧("click_gift_announcement", zIsChecked2);
                        break;
                    case 3:
                        ॺलऎऑ r6 = RoomSettingsByAudienceActivity.f٤٣٣٧;
                        boolean zIsChecked3 = roomSettingsByAudienceActivity.m٤١٩٨().sbRoomEntryInformation.isChecked();
                        roomSettingsByAudienceActivity.m٤١٩٦().setRoomEntryInformationNotice(zIsChecked3);
                        roomSettingsByAudienceActivity.m٤١٩٧("click_room_entry_information", zIsChecked3);
                        break;
                    case 4:
                        ॺलऎऑ r2 = RoomSettingsByAudienceActivity.f٤٣٣٧;
                        boolean zIsChecked4 = roomSettingsByAudienceActivity.m٤١٩٨().sbGiftEffect.isChecked();
                        roomSettingsByAudienceActivity.m٤١٩٦().setGiftEffectNotice(zIsChecked4);
                        roomSettingsByAudienceActivity.m٤١٩٧("click_gift_special_effects", zIsChecked4);
                        CoreManager.notifyClients(IAudienceRoomCoreClient.class, "onGiftEffectNoticeChange", new Object[]{Boolean.valueOf(zIsChecked4)});
                        break;
                    default:
                        ॺलऎऑ r7 = RoomSettingsByAudienceActivity.f٤٣٣٧;
                        boolean zIsChecked5 = roomSettingsByAudienceActivity.m٤١٩٨().sbPublicScreenNews.isChecked();
                        roomSettingsByAudienceActivity.m٤١٩٦().setPublicScreenNewsNotice(zIsChecked5);
                        roomSettingsByAudienceActivity.m٤١٩٧("click_game_notifications", zIsChecked5);
                        break;
                }
            }
        });
        final int i6 = 5;
        m٤١٩٨().sbPublicScreenNews.setOnClickListener(new View.OnClickListener(this) { // from class: भॻओम.ॺटॸऎ

            public final /* synthetic */ RoomSettingsByAudienceActivity f١٢٦٢٧;

            {
                this.f١٢٦٢٧ = this;
            }

            public final void onClick(View view) {
                RoomSettingsByAudienceActivity roomSettingsByAudienceActivity = this.f١٢٦٢٧;
                switch (i6) {
                    case 0:
                        ॺलऎऑ r1 = RoomSettingsByAudienceActivity.f٤٣٣٧;
                        roomSettingsByAudienceActivity.m٤١٩٦().allNoticeChanged(roomSettingsByAudienceActivity.m٤١٩٨().sbAllNotices.isChecked());
                        roomSettingsByAudienceActivity.m٤١٩٨().setAudienceConfig(roomSettingsByAudienceActivity.m٤١٩٦());
                        CoreManager.notifyClients(IAudienceRoomCoreClient.class, "onAllNoticeChange", new Object[]{Boolean.valueOf(roomSettingsByAudienceActivity.m٤١٩٨().sbAllNotices.isChecked())});
                        break;
                    case 1:
                        ॺलऎऑ r4 = RoomSettingsByAudienceActivity.f٤٣٣٧;
                        boolean zIsChecked = roomSettingsByAudienceActivity.m٤١٩٨().sbCoinReturnNotice.isChecked();
                        roomSettingsByAudienceActivity.m٤١٩٦().setCoinReturnNotice(zIsChecked);
                        roomSettingsByAudienceActivity.m٤١٩٧("click_lucky_gift_notifications", zIsChecked);
                        break;
                    case 2:
                        ॺलऎऑ r5 = RoomSettingsByAudienceActivity.f٤٣٣٧;
                        boolean zIsChecked2 = roomSettingsByAudienceActivity.m٤١٩٨().sbGiftAnnouncement.isChecked();
                        roomSettingsByAudienceActivity.m٤١٩٦().setGiftAnnouncementNotice(zIsChecked2);
                        roomSettingsByAudienceActivity.m٤١٩٧("click_gift_announcement", zIsChecked2);
                        break;
                    case 3:
                        ॺलऎऑ r6 = RoomSettingsByAudienceActivity.f٤٣٣٧;
                        boolean zIsChecked3 = roomSettingsByAudienceActivity.m٤١٩٨().sbRoomEntryInformation.isChecked();
                        roomSettingsByAudienceActivity.m٤١٩٦().setRoomEntryInformationNotice(zIsChecked3);
                        roomSettingsByAudienceActivity.m٤١٩٧("click_room_entry_information", zIsChecked3);
                        break;
                    case 4:
                        ॺलऎऑ r2 = RoomSettingsByAudienceActivity.f٤٣٣٧;
                        boolean zIsChecked4 = roomSettingsByAudienceActivity.m٤١٩٨().sbGiftEffect.isChecked();
                        roomSettingsByAudienceActivity.m٤١٩٦().setGiftEffectNotice(zIsChecked4);
                        roomSettingsByAudienceActivity.m٤١٩٧("click_gift_special_effects", zIsChecked4);
                        CoreManager.notifyClients(IAudienceRoomCoreClient.class, "onGiftEffectNoticeChange", new Object[]{Boolean.valueOf(zIsChecked4)});
                        break;
                    default:
                        ॺलऎऑ r7 = RoomSettingsByAudienceActivity.f٤٣٣٧;
                        boolean zIsChecked5 = roomSettingsByAudienceActivity.m٤١٩٨().sbPublicScreenNews.isChecked();
                        roomSettingsByAudienceActivity.m٤١٩٦().setPublicScreenNewsNotice(zIsChecked5);
                        roomSettingsByAudienceActivity.m٤١٩٧("click_game_notifications", zIsChecked5);
                        break;
                }
            }
        });
    }

    @Override // com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public final void onDestroy() {
        AudienceConfigManager.bindRoomConfig(m٤١٩٦());
        DemoCache.saveAudienceRoomConfig(m٤١٩٦());
        super.onDestroy();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.ॿशऔठ] */
    public final AudienceRoomConfig m٤١٩٦() {
        return (AudienceRoomConfig) this.f٤٣٣٩.getValue();
    }

    public final void m٤١٩٧(String str, boolean z) {
        if (z) {
            FirebaseStatisticManager.onFirebaseEvent(str);
        }
        m٤١٩٦().checkAllNoticeOpenState();
        m٤١٩٨().setAudienceConfig(m٤١٩٦());
    }

    public final ActivityRoomSettingsByAudienceBinding m٤١٩٨() {
        return this.f٤٣٤٠.ओथऱछ(this, f٤٣٣٨[0]);
    }

    @Override // com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}