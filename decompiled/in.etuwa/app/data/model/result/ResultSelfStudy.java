package in.etuwa.app.data.model.result;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ResultSelfStudy.kt */
/* JADX INFO: loaded from: classes3.dex */
public final /* data */ class ResultSelfStudy {

    @SerializedName("max_mark")
    @Expose
    private final String maxMark;
    private final String name;

    @SerializedName("obtained_mark")
    @Expose
    private final String obtainMark;
    private final String subject;

    public ResultSelfStudy() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ ResultSelfStudy copy$default(ResultSelfStudy resultSelfStudy, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = resultSelfStudy.subject;
        }
        if ((i & 2) != 0) {
            str2 = resultSelfStudy.name;
        }
        if ((i & 4) != 0) {
            str3 = resultSelfStudy.maxMark;
        }
        if ((i & 8) != 0) {
            str4 = resultSelfStudy.obtainMark;
        }
        return resultSelfStudy.copy(str, str2, str3, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSubject() {
        return this.subject;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getMaxMark() {
        return this.maxMark;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getObtainMark() {
        return this.obtainMark;
    }

    public final ResultSelfStudy copy(String subject, String name, String maxMark, String obtainMark) {
        Intrinsics.checkNotNullParameter(subject, "subject");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(maxMark, "maxMark");
        Intrinsics.checkNotNullParameter(obtainMark, "obtainMark");
        return new ResultSelfStudy(subject, name, maxMark, obtainMark);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ResultSelfStudy)) {
            return false;
        }
        ResultSelfStudy resultSelfStudy = (ResultSelfStudy) other;
        return Intrinsics.areEqual(this.subject, resultSelfStudy.subject) && Intrinsics.areEqual(this.name, resultSelfStudy.name) && Intrinsics.areEqual(this.maxMark, resultSelfStudy.maxMark) && Intrinsics.areEqual(this.obtainMark, resultSelfStudy.obtainMark);
    }

    public int hashCode() {
        return (((((this.subject.hashCode() * 31) + this.name.hashCode()) * 31) + this.maxMark.hashCode()) * 31) + this.obtainMark.hashCode();
    }

    public String toString() {
        return "ResultSelfStudy(subject=" + this.subject + ", name=" + this.name + ", maxMark=" + this.maxMark + ", obtainMark=" + this.obtainMark + ")";
    }

    public ResultSelfStudy(String subject, String name, String maxMark, String obtainMark) {
        Intrinsics.checkNotNullParameter(subject, "subject");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(maxMark, "maxMark");
        Intrinsics.checkNotNullParameter(obtainMark, "obtainMark");
        this.subject = subject;
        this.name = name;
        this.maxMark = maxMark;
        this.obtainMark = obtainMark;
    }

    public /* synthetic */ ResultSelfStudy(String str, String str2, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? "" : str4);
    }

    public final String getSubject() {
        return this.subject;
    }

    public final String getName() {
        return this.name;
    }

    public final String getMaxMark() {
        return this.maxMark;
    }

    public final String getObtainMark() {
        return this.obtainMark;
    }
}