#include <jni.h>
#include <string>

extern "C"
JNIEXPORT jstring JNICALL
Java_com_classicred_multi_MainActivity_getNativeStatus(
        JNIEnv* env,
        jobject /* this */) {

    std::string status = "CLASSIC RED - Motor nativo preparado";

    return env->NewStringUTF(status.c_str());
}
