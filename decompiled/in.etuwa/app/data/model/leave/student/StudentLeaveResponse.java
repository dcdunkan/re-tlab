package in.etuwa.app.data.model.leave.student;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.messaging.Constants;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StudentLeaveResponse.kt */
/* JADX INFO: loaded from: classes3.dex */
public final /* data */ class StudentLeaveResponse {
    private final String error;

    @SerializedName("leaves")
    @Expose
    private final ArrayList<StudentLeave> leaves;
    private final boolean login;
    private final boolean success;

    public StudentLeaveResponse() {
        this(false, false, null, null, 15, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ StudentLeaveResponse copy$default(StudentLeaveResponse studentLeaveResponse, boolean z, boolean z2, String str, ArrayList arrayList, int i, Object obj) {
        if ((i & 1) != 0) {
            z = studentLeaveResponse.login;
        }
        if ((i & 2) != 0) {
            z2 = studentLeaveResponse.success;
        }
        if ((i & 4) != 0) {
            str = studentLeaveResponse.error;
        }
        if ((i & 8) != 0) {
            arrayList = studentLeaveResponse.leaves;
        }
        return studentLeaveResponse.copy(z, z2, str, arrayList);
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
    public final String getError() {
        return this.error;
    }

    public final ArrayList<StudentLeave> component4() {
        return this.leaves;
    }

    public final StudentLeaveResponse copy(boolean login, boolean success, String error, ArrayList<StudentLeave> leaves) {
        return new StudentLeaveResponse(login, success, error, leaves);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StudentLeaveResponse)) {
            return false;
        }
        StudentLeaveResponse studentLeaveResponse = (StudentLeaveResponse) other;
        return this.login == studentLeaveResponse.login && this.success == studentLeaveResponse.success && Intrinsics.areEqual(this.error, studentLeaveResponse.error) && Intrinsics.areEqual(this.leaves, studentLeaveResponse.leaves);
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
        String str = this.error;
        int iHashCode = (i2 + (str == null ? 0 : str.hashCode())) * 31;
        ArrayList<StudentLeave> arrayList = this.leaves;
        return iHashCode + (arrayList != null ? arrayList.hashCode() : 0);
    }

    public String toString() {
        return "StudentLeaveResponse(login=" + this.login + ", success=" + this.success + ", error=" + this.error + ", leaves=" + this.leaves + ")";
    }

    public StudentLeaveResponse(boolean z, boolean z2, String str, ArrayList<StudentLeave> arrayList) {
        this.login = z;
        this.success = z2;
        this.error = str;
        this.leaves = arrayList;
    }

    public /* synthetic */ StudentLeaveResponse(boolean z, boolean z2, String str, ArrayList arrayList, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? false : z2, (i & 4) != 0 ? null : str, (i & 8) != 0 ? null : arrayList);
    }

    public final boolean getLogin() {
        return this.login;
    }

    public final boolean getSuccess() {
        return this.success;
    }

    public final String getError() {
        return this.error;
    }

    public final ArrayList<StudentLeave> getLeaves() {
        return this.leaves;
    }
}