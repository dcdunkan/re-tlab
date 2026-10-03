package in.etuwa.app.data.model.examregister;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: ExamSettingsFlagsResponse.kt */
/* JADX INFO: loaded from: classes3.dex */
public final /* data */ class ExamSettings {
    private final boolean is_def_course_sel_enabled;
    private final boolean is_disclaimer_enabled;

    /* JADX WARN: Illegal instructions before constructor call */
    public ExamSettings() {
        boolean z = false;
        this(z, z, 3, null);
    }

    public static /* synthetic */ ExamSettings copy$default(ExamSettings examSettings, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            z = examSettings.is_def_course_sel_enabled;
        }
        if ((i & 2) != 0) {
            z2 = examSettings.is_disclaimer_enabled;
        }
        return examSettings.copy(z, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIs_def_course_sel_enabled() {
        return this.is_def_course_sel_enabled;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIs_disclaimer_enabled() {
        return this.is_disclaimer_enabled;
    }

    public final ExamSettings copy(boolean is_def_course_sel_enabled, boolean is_disclaimer_enabled) {
        return new ExamSettings(is_def_course_sel_enabled, is_disclaimer_enabled);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExamSettings)) {
            return false;
        }
        ExamSettings examSettings = (ExamSettings) other;
        return this.is_def_course_sel_enabled == examSettings.is_def_course_sel_enabled && this.is_disclaimer_enabled == examSettings.is_disclaimer_enabled;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    public int hashCode() {
        boolean z = this.is_def_course_sel_enabled;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int i = r0 * 31;
        boolean z2 = this.is_disclaimer_enabled;
        return i + (z2 ? 1 : z2);
    }

    public String toString() {
        return "ExamSettings(is_def_course_sel_enabled=" + this.is_def_course_sel_enabled + ", is_disclaimer_enabled=" + this.is_disclaimer_enabled + ")";
    }

    public ExamSettings(boolean z, boolean z2) {
        this.is_def_course_sel_enabled = z;
        this.is_disclaimer_enabled = z2;
    }

    public /* synthetic */ ExamSettings(boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? false : z2);
    }

    public final boolean is_def_course_sel_enabled() {
        return this.is_def_course_sel_enabled;
    }

    public final boolean is_disclaimer_enabled() {
        return this.is_disclaimer_enabled;
    }
}