package com.tongdaxing.erban.libcommon.net.rxnet.service;

import java.util.Map;
import okhttp3.ResponseBody;
import retrofit2.ञड़ख़ॡ;
import ॷॹणश.अधबह;
import ॷॹणश.अरचॶ;
import ॷॹणश.इॡॵग;
import ॷॹणश.ईॽॺड;
import ॷॹणश.भधगप;
import ॷॹणश.ॺटॸऎ;
import ॷॹणश.ॺलऎऑ;

public interface RxNetService {
    @ईॽॺड
    ञड़ख़ॡ<ResponseBody> getCallAddHeader(@भधगप String str, @ॺटॸऎ Map<String, String> map, @अरचॶ Map<String, String> map2);

    @अधबह
    @इॡॵग
    ञड़ख़ॡ<ResponseBody> postCallAddHeader(@भधगप String str, @ॺटॸऎ Map<String, String> map, @ॺलऎऑ Map<String, String> map2);
}