package com.android.server;

import android.content.Context;
import android.os.Build;
import android.provider.Settings;
import android.text.TextUtils;

/**
 * 为 system_server 内的其他服务提供设备信息。
 *
 * @hide
 */
public final class DeviceInfoService extends SystemService {
    public DeviceInfoService(Context context) {
        super(context);
    }

    @Override
    public void onStart() {
        publishLocalService(DeviceInfoService.class, this);
    }

    /** 每次读取当前设备名称，以便及时反映用户的修改。名称为空时返回机型。 */
    public String getDeviceName() {
        String name = Settings.Global.getString(
                getContext().getContentResolver(), Settings.Global.DEVICE_NAME);
        return TextUtils.isEmpty(name) ? Build.MODEL : name;
    }

    /**
     * 返回设备硬件序列号，系统无法提供时可能返回 {@link Build#UNKNOWN}。
     *
     * @throws SecurityException 系统拒绝读取序列号时抛出
     */
    public String getSerialNumber() {
        return Build.getSerial();
    }
}
