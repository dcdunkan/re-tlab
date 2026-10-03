package in.etuwa.app.data.model.calendar;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CalendarResponse.kt */
/* JADX INFO: loaded from: classes3.dex */
public final /* data */ class AttendanceDetails {
    private final String _etag;

    @SerializedName("attendance_forthemonth")
    @Expose
    private final String attendance_forthemonth;

    @SerializedName("attendance_forthesem")
    @Expose
    private final String attendance_forthesem;

    public static /* synthetic */ AttendanceDetails copy$default(AttendanceDetails attendanceDetails, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = attendanceDetails.attendance_forthemonth;
        }
        if ((i & 2) != 0) {
            str2 = attendanceDetails.attendance_forthesem;
        }
        if ((i & 4) != 0) {
            str3 = attendanceDetails._etag;
        }
        return attendanceDetails.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAttendance_forthemonth() {
        return this.attendance_forthemonth;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAttendance_forthesem() {
        return this.attendance_forthesem;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String get_etag() {
        return this._etag;
    }

    public final AttendanceDetails copy(String attendance_forthemonth, String attendance_forthesem, String _etag) {
        Intrinsics.checkNotNullParameter(attendance_forthemonth, "attendance_forthemonth");
        Intrinsics.checkNotNullParameter(attendance_forthesem, "attendance_forthesem");
        Intrinsics.checkNotNullParameter(_etag, "_etag");
        return new AttendanceDetails(attendance_forthemonth, attendance_forthesem, _etag);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AttendanceDetails)) {
            return false;
        }
        AttendanceDetails attendanceDetails = (AttendanceDetails) other;
        return Intrinsics.areEqual(this.attendance_forthemonth, attendanceDetails.attendance_forthemonth) && Intrinsics.areEqual(this.attendance_forthesem, attendanceDetails.attendance_forthesem) && Intrinsics.areEqual(this._etag, attendanceDetails._etag);
    }

    public int hashCode() {
        return (((this.attendance_forthemonth.hashCode() * 31) + this.attendance_forthesem.hashCode()) * 31) + this._etag.hashCode();
    }

    public String toString() {
        return "AttendanceDetails(attendance_forthemonth=" + this.attendance_forthemonth + ", attendance_forthesem=" + this.attendance_forthesem + ", _etag=" + this._etag + ")";
    }

    public AttendanceDetails(String attendance_forthemonth, String attendance_forthesem, String _etag) {
        Intrinsics.checkNotNullParameter(attendance_forthemonth, "attendance_forthemonth");
        Intrinsics.checkNotNullParameter(attendance_forthesem, "attendance_forthesem");
        Intrinsics.checkNotNullParameter(_etag, "_etag");
        this.attendance_forthemonth = attendance_forthemonth;
        this.attendance_forthesem = attendance_forthesem;
        this._etag = _etag;
    }

    public final String getAttendance_forthemonth() {
        return this.attendance_forthemonth;
    }

    public final String getAttendance_forthesem() {
        return this.attendance_forthesem;
    }

    public final String get_etag() {
        return this._etag;
    }
}