package in.etuwa.app.data.model.feeengineer.payment;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FeeEngineerResponse.kt */
/* JADX INFO: loaded from: classes3.dex */
public final /* data */ class FeeEngineerResponse {

    @SerializedName("disable_student_academic_fee_payment")
    @Expose
    private final Boolean disableStudentAcademicFeePayment;

    @SerializedName("fees")
    @Expose
    private final ArrayList<FeeEngineer> fees;

    @SerializedName(FirebaseAnalytics.Event.LOGIN)
    @Expose
    private final boolean login;

    @SerializedName("message")
    @Expose
    private final String message;

    @SerializedName("success")
    @Expose
    private final boolean success;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FeeEngineerResponse copy$default(FeeEngineerResponse feeEngineerResponse, boolean z, boolean z2, String str, ArrayList arrayList, Boolean bool, int i, Object obj) {
        if ((i & 1) != 0) {
            z = feeEngineerResponse.login;
        }
        if ((i & 2) != 0) {
            z2 = feeEngineerResponse.success;
        }
        boolean z3 = z2;
        if ((i & 4) != 0) {
            str = feeEngineerResponse.message;
        }
        String str2 = str;
        if ((i & 8) != 0) {
            arrayList = feeEngineerResponse.fees;
        }
        ArrayList arrayList2 = arrayList;
        if ((i & 16) != 0) {
            bool = feeEngineerResponse.disableStudentAcademicFeePayment;
        }
        return feeEngineerResponse.copy(z, z3, str2, arrayList2, bool);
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

    public final ArrayList<FeeEngineer> component4() {
        return this.fees;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Boolean getDisableStudentAcademicFeePayment() {
        return this.disableStudentAcademicFeePayment;
    }

    public final FeeEngineerResponse copy(boolean login, boolean success, String message, ArrayList<FeeEngineer> fees, Boolean disableStudentAcademicFeePayment) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(fees, "fees");
        return new FeeEngineerResponse(login, success, message, fees, disableStudentAcademicFeePayment);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FeeEngineerResponse)) {
            return false;
        }
        FeeEngineerResponse feeEngineerResponse = (FeeEngineerResponse) other;
        return this.login == feeEngineerResponse.login && this.success == feeEngineerResponse.success && Intrinsics.areEqual(this.message, feeEngineerResponse.message) && Intrinsics.areEqual(this.fees, feeEngineerResponse.fees) && Intrinsics.areEqual(this.disableStudentAcademicFeePayment, feeEngineerResponse.disableStudentAcademicFeePayment);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v10 */
    public int hashCode() {
        boolean z = this.login;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int i = r0 * 31;
        boolean z2 = this.success;
        int iHashCode = (((((i + (z2 ? 1 : z2)) * 31) + this.message.hashCode()) * 31) + this.fees.hashCode()) * 31;
        Boolean bool = this.disableStudentAcademicFeePayment;
        return iHashCode + (bool == null ? 0 : bool.hashCode());
    }

    public String toString() {
        return "FeeEngineerResponse(login=" + this.login + ", success=" + this.success + ", message=" + this.message + ", fees=" + this.fees + ", disableStudentAcademicFeePayment=" + this.disableStudentAcademicFeePayment + ")";
    }

    public FeeEngineerResponse(boolean z, boolean z2, String message, ArrayList<FeeEngineer> fees, Boolean bool) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(fees, "fees");
        this.login = z;
        this.success = z2;
        this.message = message;
        this.fees = fees;
        this.disableStudentAcademicFeePayment = bool;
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

    public final ArrayList<FeeEngineer> getFees() {
        return this.fees;
    }

    public /* synthetic */ FeeEngineerResponse(boolean z, boolean z2, String str, ArrayList arrayList, Boolean bool, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, z2, str, arrayList, (i & 16) != 0 ? false : bool);
    }

    public final Boolean getDisableStudentAcademicFeePayment() {
        return this.disableStudentAcademicFeePayment;
    }
}