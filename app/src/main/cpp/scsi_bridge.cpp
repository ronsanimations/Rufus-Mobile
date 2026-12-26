#include <jni.h>
#include <cstdint>
extern "C" {
#include "scsi_bot.h"
}

extern "C" JNIEXPORT jlong JNICALL
Java_com_rufusmobile_app_usb_NativeScsiClient_nativeProbe(JNIEnv*, jobject, jint fd) {
    scsi_device_t dev{};
    if (scsi_probe_fd(fd, &dev) != 0) return -1L;
    return static_cast<jlong>(dev.block_size);
}

extern "C" JNIEXPORT jint JNICALL
Java_com_rufusmobile_app_usb_NativeScsiClient_nativeWriteChunk(
        JNIEnv* env, jobject, jint fd, jlong lba, jbyteArray data, jint length) {
    if (!data || length <= 0) return -1;
    jbyte* ptr = env->GetByteArrayElements(data, nullptr);
    if (!ptr) return -1;
    scsi_device_t dev{fd, 512, 0};
    int rc = scsi_write_blocks(&dev, static_cast<uint64_t>(lba),
                               reinterpret_cast<const uint8_t*>(ptr),
                               static_cast<uint32_t>(length / 512));
    env->ReleaseByteArrayElements(data, ptr, JNI_ABORT);
    return rc;
}