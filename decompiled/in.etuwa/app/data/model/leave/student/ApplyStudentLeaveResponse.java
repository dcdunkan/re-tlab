package in.etuwa.app.data.model.leave.student;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.crashlytics.buildtools.reloc.org.apache.commons.io.IOUtils;
import com.google.firebase.messaging.Constants;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ApplyStudentLeaveResponse.kt */
/* JADX INFO: loaded from: classes3.dex */
public final /* data */ class ApplyStudentLeaveResponse {
    private final JsonElement error;
    private final boolean login;
    private final String message;
    private final boolean success;

    public ApplyStudentLeaveResponse() {
        this(false, false, null, null, 15, null);
    }

    public static /* synthetic */ ApplyStudentLeaveResponse copy$default(ApplyStudentLeaveResponse applyStudentLeaveResponse, boolean z, boolean z2, String str, JsonElement jsonElement, int i, Object obj) {
        if ((i & 1) != 0) {
            z = applyStudentLeaveResponse.login;
        }
        if ((i & 2) != 0) {
            z2 = applyStudentLeaveResponse.success;
        }
        if ((i & 4) != 0) {
            str = applyStudentLeaveResponse.message;
        }
        if ((i & 8) != 0) {
            jsonElement = applyStudentLeaveResponse.error;
        }
        return applyStudentLeaveResponse.copy(z, z2, str, jsonElement);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getLogin() {
        return this.login;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getSuccess() {
        return this.success;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final JsonElement getError() {
        return this.error;
    }

    public final ApplyStudentLeaveResponse copy(boolean login, boolean success, String message, JsonElement error) {
        return new ApplyStudentLeaveResponse(login, success, message, error);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ApplyStudentLeaveResponse)) {
            return false;
        }
        ApplyStudentLeaveResponse applyStudentLeaveResponse = (ApplyStudentLeaveResponse) other;
        return this.login == applyStudentLeaveResponse.login && this.success == applyStudentLeaveResponse.success && Intrinsics.areEqual(this.message, applyStudentLeaveResponse.message) && Intrinsics.areEqual(this.error, applyStudentLeaveResponse.error);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v7 */
    public int hashCode() {
        boolean z = this.login;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int i = r0 * 31;
        boolean z2 = this.success;
        int i2 = (i + (z2 ? 1 : z2)) * 31;
        String str = this.message;
        int iHashCode = (i2 + (str == null ? 0 : str.hashCode())) * 31;
        JsonElement jsonElement = this.error;
        return iHashCode + (jsonElement != null ? jsonElement.hashCode() : 0);
    }

    public String toString() {
        return "ApplyStudentLeaveResponse(login=" + this.login + ", success=" + this.success + ", message=" + this.message + ", error=" + this.error + ")";
    }

    public ApplyStudentLeaveResponse(boolean z, boolean z2, String str, JsonElement jsonElement) {
        this.login = z;
        this.success = z2;
        this.message = str;
        this.error = jsonElement;
    }

    public /* synthetic */ ApplyStudentLeaveResponse(boolean z, boolean z2, String str, JsonElement jsonElement, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? false : z2, (i & 4) != 0 ? null : str, (i & 8) != 0 ? null : jsonElement);
    }

    public final boolean getLogin() {
        return this.login;
    }

    public final boolean getSuccess() {
        return this.success;
    }

    public final String getMessage() {
        return this.message;
    }

    public final JsonElement getError() {
        return this.error;
    }

    public final String getErrorMessage() {
        JsonElement jsonElement = this.error;
        if (jsonElement == null || jsonElement.isJsonNull()) {
            String str = this.message;
            return str == null ? "Something went wrong!" : str;
        }
        if (this.error.isJsonPrimitive()) {
            String asString = this.error.getAsString();
            Intrinsics.checkNotNullExpressionValue(asString, "error.asString");
            return asString;
        }
        if (!this.error.isJsonObject()) {
            return "Something went wrong!";
        }
        JsonObject asJsonObject = this.error.getAsJsonObject();
        StringBuilder sb = new StringBuilder();
        Iterator<String> it = asJsonObject.keySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            JsonElement jsonElement2 = asJsonObject.get(it.next());
            if (jsonElement2.isJsonArray()) {
                for (JsonElement jsonElement3 : jsonElement2.getAsJsonArray()) {
                    if (sb.length() > 0) {
                        sb.append(IOUtils.LINE_SEPARATOR_UNIX);
                    }
                    sb.append(jsonElement3.getAsString());
                }
            } else if (jsonElement2.isJsonPrimitive()) {
                if (sb.length() > 0) {
                    sb.append(IOUtils.LINE_SEPARATOR_UNIX);
                }
                sb.append(jsonElement2.getAsString());
            }
        }
        if (!(sb.length() > 0)) {
            return "Validation error";
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "sb.toString()");
        return string;
    }
}