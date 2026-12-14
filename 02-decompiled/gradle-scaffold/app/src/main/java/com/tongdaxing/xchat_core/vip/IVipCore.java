package com.tongdaxing.xchat_core.vip;

import com.tongdaxing.xchat_framework.coremanager.IBaseCore;

public interface IVipCore extends IBaseCore {
    public static final int SCENES_CHECK_VISITORS = 1;
    public static final int SCENES_DELETE_VISIT_RECORD = 2;
    public static final int SCENES_FOLLOW_INTO_THE_TOOM = 3;
    public static final int SCENES_UPLOAD_GIF_PRIVATE_PHOTO = 4;

    void getVipGrade(String str, int i);

    void purseVip(String str, int i, int i2);
}