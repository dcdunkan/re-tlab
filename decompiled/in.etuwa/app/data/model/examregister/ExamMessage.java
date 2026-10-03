package in.etuwa.app.data.model.examregister;

import com.itextpdf.forms.xfdf.XfdfConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ExamMessage.kt */
/* JADX INFO: loaded from: classes3.dex */
public final /* data */ class ExamMessage {
    private final String amount;
    private final String course;
    private final Object fineAmount;
    private final String fixed_amount;
    private final String head;
    private final String is_eligible;
    private final String totalAmount;
    private final String type;

    public ExamMessage() {
        this(null, null, null, null, null, null, null, null, 255, null);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCourse() {
        return this.course;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getHead() {
        return this.head;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getIs_eligible() {
        return this.is_eligible;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getAmount() {
        return this.amount;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getFixed_amount() {
        return this.fixed_amount;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Object getFineAmount() {
        return this.fineAmount;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getTotalAmount() {
        return this.totalAmount;
    }

    public final ExamMessage copy(String course, String head, String type, String is_eligible, String amount, String fixed_amount, Object fineAmount, String totalAmount) {
        return new ExamMessage(course, head, type, is_eligible, amount, fixed_amount, fineAmount, totalAmount);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExamMessage)) {
            return false;
        }
        ExamMessage examMessage = (ExamMessage) other;
        return Intrinsics.areEqual(this.course, examMessage.course) && Intrinsics.areEqual(this.head, examMessage.head) && Intrinsics.areEqual(this.type, examMessage.type) && Intrinsics.areEqual(this.is_eligible, examMessage.is_eligible) && Intrinsics.areEqual(this.amount, examMessage.amount) && Intrinsics.areEqual(this.fixed_amount, examMessage.fixed_amount) && Intrinsics.areEqual(this.fineAmount, examMessage.fineAmount) && Intrinsics.areEqual(this.totalAmount, examMessage.totalAmount);
    }

    public int hashCode() {
        String str = this.course;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.head;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.type;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.is_eligible;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.amount;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.fixed_amount;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Object obj = this.fineAmount;
        int iHashCode7 = (iHashCode6 + (obj == null ? 0 : obj.hashCode())) * 31;
        String str7 = this.totalAmount;
        return iHashCode7 + (str7 != null ? str7.hashCode() : 0);
    }

    public String toString() {
        return "ExamMessage(course=" + this.course + ", head=" + this.head + ", type=" + this.type + ", is_eligible=" + this.is_eligible + ", amount=" + this.amount + ", fixed_amount=" + this.fixed_amount + ", fineAmount=" + this.fineAmount + ", totalAmount=" + this.totalAmount + ")";
    }

    public ExamMessage(String str, String str2, String str3, String str4, String str5, String str6, Object obj, String str7) {
        this.course = str;
        this.head = str2;
        this.type = str3;
        this.is_eligible = str4;
        this.amount = str5;
        this.fixed_amount = str6;
        this.fineAmount = obj;
        this.totalAmount = str7;
    }

    public /* synthetic */ ExamMessage(String str, String str2, String str3, String str4, String str5, String str6, Object obj, String str7, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? null : str6, (i & 64) != 0 ? null : obj, (i & 128) == 0 ? str7 : null);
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

    public final String getAmount() {
        return this.amount;
    }

    public final String getFixed_amount() {
        return this.fixed_amount;
    }

    public final Object getFineAmount() {
        return this.fineAmount;
    }

    public final String getTotalAmount() {
        return this.totalAmount;
    }
}