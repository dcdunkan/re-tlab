package in.etuwa.app.data.model.examregister;

import android.os.Parcel;
import android.os.Parcelable;
import com.itextpdf.forms.xfdf.XfdfConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ExamPay.kt */
/* JADX INFO: loaded from: classes3.dex */
public final /* data */ class ExamPay implements Parcelable {
    public static final Parcelable.Creator<ExamPay> CREATOR = new Creator();
    private final String amount;
    private final String course;
    private final String fineAmount;
    private final String fixed_amount;
    private final String head;
    private final String is_eligible;
    private final String totalAmount;
    private final String type;

    /* JADX INFO: compiled from: ExamPay.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<ExamPay> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ExamPay createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ExamPay(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ExamPay[] newArray(int i) {
            return new ExamPay[i];
        }
    }

    public ExamPay() {
        this(null, null, null, null, null, null, null, null, 255, null);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAmount() {
        return this.amount;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getFixed_amount() {
        return this.fixed_amount;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getFineAmount() {
        return this.fineAmount;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTotalAmount() {
        return this.totalAmount;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getCourse() {
        return this.course;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getHead() {
        return this.head;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getIs_eligible() {
        return this.is_eligible;
    }

    public final ExamPay copy(String amount, String fixed_amount, String fineAmount, String totalAmount, String course, String head, String type, String is_eligible) {
        return new ExamPay(amount, fixed_amount, fineAmount, totalAmount, course, head, type, is_eligible);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExamPay)) {
            return false;
        }
        ExamPay examPay = (ExamPay) other;
        return Intrinsics.areEqual(this.amount, examPay.amount) && Intrinsics.areEqual(this.fixed_amount, examPay.fixed_amount) && Intrinsics.areEqual(this.fineAmount, examPay.fineAmount) && Intrinsics.areEqual(this.totalAmount, examPay.totalAmount) && Intrinsics.areEqual(this.course, examPay.course) && Intrinsics.areEqual(this.head, examPay.head) && Intrinsics.areEqual(this.type, examPay.type) && Intrinsics.areEqual(this.is_eligible, examPay.is_eligible);
    }

    public int hashCode() {
        String str = this.amount;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.fixed_amount;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.fineAmount;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.totalAmount;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.course;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.head;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.type;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.is_eligible;
        return iHashCode7 + (str8 != null ? str8.hashCode() : 0);
    }

    public String toString() {
        return "ExamPay(amount=" + this.amount + ", fixed_amount=" + this.fixed_amount + ", fineAmount=" + this.fineAmount + ", totalAmount=" + this.totalAmount + ", course=" + this.course + ", head=" + this.head + ", type=" + this.type + ", is_eligible=" + this.is_eligible + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "out");
        parcel.writeString(this.amount);
        parcel.writeString(this.fixed_amount);
        parcel.writeString(this.fineAmount);
        parcel.writeString(this.totalAmount);
        parcel.writeString(this.course);
        parcel.writeString(this.head);
        parcel.writeString(this.type);
        parcel.writeString(this.is_eligible);
    }

    public ExamPay(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        this.amount = str;
        this.fixed_amount = str2;
        this.fineAmount = str3;
        this.totalAmount = str4;
        this.course = str5;
        this.head = str6;
        this.type = str7;
        this.is_eligible = str8;
    }

    public /* synthetic */ ExamPay(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? null : str6, (i & 64) != 0 ? null : str7, (i & 128) == 0 ? str8 : null);
    }

    public final String getAmount() {
        return this.amount;
    }

    public final String getFixed_amount() {
        return this.fixed_amount;
    }

    public final String getFineAmount() {
        return this.fineAmount;
    }

    public final String getTotalAmount() {
        return this.totalAmount;
    }

    public final String getCourse() {
        return this.course;
    }

    public final String getHead() {
        return this.head;
    }

    public final String getType() {
        return this.type;
    }

    public final String is_eligible() {
        return this.is_eligible;
    }
}