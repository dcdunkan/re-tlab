package in.etuwa.app.data.model.leave.student;

import androidx.core.app.NotificationCompat;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StudentLeave.kt */
/* JADX INFO: loaded from: classes3.dex */
public final /* data */ class StudentLeave {

    @SerializedName("create_time")
    @Expose
    private final String createTime;

    @SerializedName(FirebaseAnalytics.Param.END_DATE)
    @Expose
    private final String endDate;
    private final String id;
    private final String reason;

    @SerializedName(FirebaseAnalytics.Param.START_DATE)
    @Expose
    private final String startDate;
    private final String status;
    private final String type;

    public static /* synthetic */ StudentLeave copy$default(StudentLeave studentLeave, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, Object obj) {
        if ((i & 1) != 0) {
            str = studentLeave.id;
        }
        if ((i & 2) != 0) {
            str2 = studentLeave.startDate;
        }
        String str8 = str2;
        if ((i & 4) != 0) {
            str3 = studentLeave.endDate;
        }
        String str9 = str3;
        if ((i & 8) != 0) {
            str4 = studentLeave.reason;
        }
        String str10 = str4;
        if ((i & 16) != 0) {
            str5 = studentLeave.type;
        }
        String str11 = str5;
        if ((i & 32) != 0) {
            str6 = studentLeave.status;
        }
        String str12 = str6;
        if ((i & 64) != 0) {
            str7 = studentLeave.createTime;
        }
        return studentLeave.copy(str, str8, str9, str10, str11, str12, str7);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getStartDate() {
        return this.startDate;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getEndDate() {
        return this.endDate;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getReason() {
        return this.reason;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getCreateTime() {
        return this.createTime;
    }

    public final StudentLeave copy(String id, String startDate, String endDate, String reason, String type, String status, String createTime) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        Intrinsics.checkNotNullParameter(endDate, "endDate");
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(createTime, "createTime");
        return new StudentLeave(id, startDate, endDate, reason, type, status, createTime);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StudentLeave)) {
            return false;
        }
        StudentLeave studentLeave = (StudentLeave) other;
        return Intrinsics.areEqual(this.id, studentLeave.id) && Intrinsics.areEqual(this.startDate, studentLeave.startDate) && Intrinsics.areEqual(this.endDate, studentLeave.endDate) && Intrinsics.areEqual(this.reason, studentLeave.reason) && Intrinsics.areEqual(this.type, studentLeave.type) && Intrinsics.areEqual(this.status, studentLeave.status) && Intrinsics.areEqual(this.createTime, studentLeave.createTime);
    }

    public int hashCode() {
        return (((((((((((this.id.hashCode() * 31) + this.startDate.hashCode()) * 31) + this.endDate.hashCode()) * 31) + this.reason.hashCode()) * 31) + this.type.hashCode()) * 31) + this.status.hashCode()) * 31) + this.createTime.hashCode();
    }

    public String toString() {
        return "StudentLeave(id=" + this.id + ", startDate=" + this.startDate + ", endDate=" + this.endDate + ", reason=" + this.reason + ", type=" + this.type + ", status=" + this.status + ", createTime=" + this.createTime + ")";
    }

    public StudentLeave(String id, String startDate, String endDate, String reason, String type, String status, String createTime) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        Intrinsics.checkNotNullParameter(endDate, "endDate");
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(createTime, "createTime");
        this.id = id;
        this.startDate = startDate;
        this.endDate = endDate;
        this.reason = reason;
        this.type = type;
        this.status = status;
        this.createTime = createTime;
    }

    public final String getId() {
        return this.id;
    }

    public final String getStartDate() {
        return this.startDate;
    }

    public final String getEndDate() {
        return this.endDate;
    }

    public final String getReason() {
        return this.reason;
    }

    public final String getType() {
        return this.type;
    }

    public final String getStatus() {
        return this.status;
    }

    public final String getCreateTime() {
        return this.createTime;
    }
}