package com.tongdaxing.xchat_core.pay;

import com.tongdaxing.xchat_core.pay.bean.WalletInfo;
import com.tongdaxing.xchat_framework.coremanager.IBaseCore;

public interface IPayCore extends IBaseCore {
    WalletInfo getCurrentWalletInfo();

    void getFirstChargeInfo();

    void getWalletInfo();

    void minusGold(double d);

    void updateGold(double d);
}