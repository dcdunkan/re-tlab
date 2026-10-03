package in.etuwa.app.data.model.transport;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.messaging.Constants;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import in.etuwa.app.data.model.transportpalai.registration.Boardings;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TransportFeeResponse.kt */
/* JADX INFO: loaded from: classes3.dex */
public final /* data */ class TransportFeeResponse {

    @SerializedName("boarding_point")
    @Expose
    private final String boarding_point;

    @SerializedName("disable_student_academic_fee_payment")
    @Expose
    private final Boolean disableStudentAcademicFeePayment;

    @SerializedName("disable_student_transport_fee_payment")
    @Expose
    private final Boolean disableStudentTransportFeePayment;

    @SerializedName(Constants.IPC_BUNDLE_KEY_SEND_ERROR)
    @Expose
    private final String error;

    @SerializedName("installments")
    @Expose
    private final ArrayList<TransportInstallments> installments;

    @SerializedName(FirebaseAnalytics.Event.LOGIN)
    @Expose
    private final boolean login;

    @SerializedName("student_id")
    @Expose
    private final String student_id;

    @SerializedName("years")
    @Expose
    private final ArrayList<Boardings> years;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getLogin() {
        return this.login;
    }

    public final ArrayList<Boardings> component2() {
        return this.years;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getBoarding_point() {
        return this.boarding_point;
    }

    public final ArrayList<TransportInstallments> component4() {
        return this.installments;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getStudent_id() {
        return this.student_id;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getError() {
        return this.error;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Boolean getDisableStudentTransportFeePayment() {
        return this.disableStudentTransportFeePayment;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Boolean getDisableStudentAcademicFeePayment() {
        return this.disableStudentAcademicFeePayment;
    }

    public final TransportFeeResponse copy(boolean login, ArrayList<Boardings> years, String boarding_point, ArrayList<TransportInstallments> installments, String student_id, String error, Boolean disableStudentTransportFeePayment, Boolean disableStudentAcademicFeePayment) {
        Intrinsics.checkNotNullParameter(years, "years");
        Intrinsics.checkNotNullParameter(boarding_point, "boarding_point");
        Intrinsics.checkNotNullParameter(installments, "installments");
        Intrinsics.checkNotNullParameter(student_id, "student_id");
        Intrinsics.checkNotNullParameter(error, "error");
        return new TransportFeeResponse(login, years, boarding_point, installments, student_id, error, disableStudentTransportFeePayment, disableStudentAcademicFeePayment);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TransportFeeResponse)) {
            return false;
        }
        TransportFeeResponse transportFeeResponse = (TransportFeeResponse) other;
        return this.login == transportFeeResponse.login && Intrinsics.areEqual(this.years, transportFeeResponse.years) && Intrinsics.areEqual(this.boarding_point, transportFeeResponse.boarding_point) && Intrinsics.areEqual(this.installments, transportFeeResponse.installments) && Intrinsics.areEqual(this.student_id, transportFeeResponse.student_id) && Intrinsics.areEqual(this.error, transportFeeResponse.error) && Intrinsics.areEqual(this.disableStudentTransportFeePayment, transportFeeResponse.disableStudentTransportFeePayment) && Intrinsics.areEqual(this.disableStudentAcademicFeePayment, transportFeeResponse.disableStudentAcademicFeePayment);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v17 */
    public int hashCode() {
        boolean z = this.login;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int iHashCode = ((((((((((r0 * 31) + this.years.hashCode()) * 31) + this.boarding_point.hashCode()) * 31) + this.installments.hashCode()) * 31) + this.student_id.hashCode()) * 31) + this.error.hashCode()) * 31;
        Boolean bool = this.disableStudentTransportFeePayment;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.disableStudentAcademicFeePayment;
        return iHashCode2 + (bool2 != null ? bool2.hashCode() : 0);
    }

    public String toString() {
        return "TransportFeeResponse(login=" + this.login + ", years=" + this.years + ", boarding_point=" + this.boarding_point + ", installments=" + this.installments + ", student_id=" + this.student_id + ", error=" + this.error + ", disableStudentTransportFeePayment=" + this.disableStudentTransportFeePayment + ", disableStudentAcademicFeePayment=" + this.disableStudentAcademicFeePayment + ")";
    }

    public TransportFeeResponse(boolean z, ArrayList<Boardings> years, String boarding_point, ArrayList<TransportInstallments> installments, String student_id, String error, Boolean bool, Boolean bool2) {
        Intrinsics.checkNotNullParameter(years, "years");
        Intrinsics.checkNotNullParameter(boarding_point, "boarding_point");
        Intrinsics.checkNotNullParameter(installments, "installments");
        Intrinsics.checkNotNullParameter(student_id, "student_id");
        Intrinsics.checkNotNullParameter(error, "error");
        this.login = z;
        this.years = years;
        this.boarding_point = boarding_point;
        this.installments = installments;
        this.student_id = student_id;
        this.error = error;
        this.disableStudentTransportFeePayment = bool;
        this.disableStudentAcademicFeePayment = bool2;
    }

    public final boolean getLogin() {
        return this.login;
    }

    public final ArrayList<Boardings> getYears() {
        return this.years;
    }

    public final String getBoarding_point() {
        return this.boarding_point;
    }

    public final ArrayList<TransportInstallments> getInstallments() {
        return this.installments;
    }

    public final String getStudent_id() {
        return this.student_id;
    }

    public final String getError() {
        return this.error;
    }

    public /* synthetic */ TransportFeeResponse(boolean z, ArrayList arrayList, String str, ArrayList arrayList2, String str2, String str3, Boolean bool, Boolean bool2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, arrayList, str, arrayList2, str2, str3, (i & 64) != 0 ? false : bool, (i & 128) != 0 ? false : bool2);
    }

    public final Boolean getDisableStudentTransportFeePayment() {
        return this.disableStudentTransportFeePayment;
    }

    public final Boolean getDisableStudentAcademicFeePayment() {
        return this.disableStudentAcademicFeePayment;
    }
}