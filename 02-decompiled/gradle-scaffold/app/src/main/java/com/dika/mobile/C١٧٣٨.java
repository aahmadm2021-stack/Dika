package com.dika.mobile;

import com.google.firebase.perf.config.RemoteConfigManager;
import com.google.firebase.perf.session.SessionManager;

public final class C١٧٣٨ implements dagger.internal.ॺलऎऑ {

    public final /* synthetic */ int f٧٢٢٧;

    public /* synthetic */ C١٧٣٨() {
        this.f٧٢٢٧ = 0;
    }

    public final Object get() {
        switch (this.f٧٢٢٧) {
            case 0:
                return new ड़छशग.ईॽॺड();
            case 1:
                com.google.firebase.perf.config.ओथऱछ r0 = com.google.firebase.perf.config.ओथऱछ.इॡॵग();
                औठशन.ओथऱछ.थछबॼ(r0);
                return r0;
            case 2:
                RemoteConfigManager remoteConfigManager = RemoteConfigManager.getInstance();
                औठशन.ओथऱछ.थछबॼ(remoteConfigManager);
                return remoteConfigManager;
            default:
                SessionManager sessionManager = SessionManager.getInstance();
                औठशन.ओथऱछ.थछबॼ(sessionManager);
                return sessionManager;
        }
    }
}