package in.etuwa.app.ui.evaluation;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.app.NotificationCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.actions.SearchIntents;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.firebase.crashlytics.buildtools.reloc.org.apache.commons.cli.HelpFormatter;
import com.google.firebase.crashlytics.buildtools.reloc.org.apache.http.client.config.CookieSpecs;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.itextpdf.styledxmlparser.css.CommonCssConstants;
import in.etuwa.app.R;
import in.etuwa.app.data.model.exam.Exam;
import in.etuwa.app.helper.EmptyViewHolder;
import in.etuwa.app.ui.attendance.bydaynew.attendaceday.AttendanceDayDialogKt;
import in.etuwa.app.ui.base.BaseViewHolder;
import in.etuwa.app.ui.exam.ExamListener;
import in.etuwa.app.utils.ToastExtKt;
import java.util.ArrayList;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: EvaluationModuleAdapter.kt */
/* JADX INFO: loaded from: classes4.dex */
public final class EvaluationModuleAdapter extends RecyclerView.Adapter<BaseViewHolder> {
    private final ArrayList<Exam> exams = new ArrayList<>();
    private final ArrayList<Exam> filteredExams = new ArrayList<>();
    private ExamListener listener;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public BaseViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (viewType == 0) {
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_empty_view, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "from(parent.context).inf…mpty_view, parent, false)");
            return new EmptyViewHolder(viewInflate);
        }
        if (viewType == 1) {
            View viewInflate2 = LayoutInflater.from(parent.getContext()).inflate(R.layout.row_exam, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate2, "from(parent.context)\n   ….row_exam, parent, false)");
            return new ViewHolder(this, viewInflate2);
        }
        View viewInflate3 = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_empty_view, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate3, "from(parent.context).inf…mpty_view, parent, false)");
        return new EmptyViewHolder(viewInflate3);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        if (this.filteredExams.size() > 0) {
            return this.filteredExams.size();
        }
        return 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        return !this.filteredExams.isEmpty() ? 1 : 0;
    }

    /* JADX INFO: compiled from: EvaluationModuleAdapter.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0010\u001a\u00020\u0011H\u0014J\u0010\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0014H\u0016R\u0016\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\f\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\r\u001a\n \u0007*\u0004\u0018\u00010\u00030\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000e\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000f\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lin/etuwa/app/ui/evaluation/EvaluationModuleAdapter$ViewHolder;", "Lin/etuwa/app/ui/base/BaseViewHolder;", "itemView", "Landroid/view/View;", "(Lin/etuwa/app/ui/evaluation/EvaluationModuleAdapter;Landroid/view/View;)V", "deleteBtn", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "dwnBtn", "issueDate", "lastDate", AttendanceDayDialogKt.ARG_SEM, "sub", "submittedView", "title", "upBtn", "clear", "", "onBind", CommonCssConstants.POSITION, "", "app_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public final class ViewHolder extends BaseViewHolder {
        private final TextView deleteBtn;
        private final TextView dwnBtn;
        private final TextView issueDate;
        private final TextView lastDate;
        private final TextView semester;
        private final TextView sub;
        private final View submittedView;
        final /* synthetic */ EvaluationModuleAdapter this$0;
        private final TextView title;
        private final TextView upBtn;

        @Override // in.etuwa.app.ui.base.BaseViewHolder
        protected void clear() {
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(EvaluationModuleAdapter evaluationModuleAdapter, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.this$0 = evaluationModuleAdapter;
            this.sub = (TextView) itemView.findViewById(R.id.exam_subject);
            this.semester = (TextView) itemView.findViewById(R.id.exm_sem);
            this.title = (TextView) itemView.findViewById(R.id.exm_title);
            this.issueDate = (TextView) itemView.findViewById(R.id.exm_issue_date);
            this.lastDate = (TextView) itemView.findViewById(R.id.exm_last_date);
            this.dwnBtn = (TextView) itemView.findViewById(R.id.exm_download);
            this.upBtn = (TextView) itemView.findViewById(R.id.exm_upload_btn);
            this.deleteBtn = (TextView) itemView.findViewById(R.id.delete_exm);
            this.submittedView = itemView.findViewById(R.id.submitted_view_module);
        }

        /* JADX WARN: Code duplicated, block: B:34:0x0138 A[Catch: Exception -> 0x0192, TryCatch #0 {Exception -> 0x0192, blocks: (B:3:0x0005, B:5:0x0037, B:7:0x0043, B:9:0x004b, B:12:0x0090, B:14:0x0096, B:16:0x00a0, B:18:0x00ab, B:22:0x00bb, B:24:0x00c8, B:26:0x00e4, B:28:0x0121, B:33:0x0132, B:46:0x0186, B:34:0x0138, B:36:0x0142, B:38:0x014a, B:43:0x0154, B:44:0x0165, B:45:0x0176, B:25:0x00d7, B:17:0x00a6, B:8:0x0046), top: B:49:0x0005 }] */
        /* JADX WARN: Code duplicated, block: B:36:0x0142 A[Catch: Exception -> 0x0192, TryCatch #0 {Exception -> 0x0192, blocks: (B:3:0x0005, B:5:0x0037, B:7:0x0043, B:9:0x004b, B:12:0x0090, B:14:0x0096, B:16:0x00a0, B:18:0x00ab, B:22:0x00bb, B:24:0x00c8, B:26:0x00e4, B:28:0x0121, B:33:0x0132, B:46:0x0186, B:34:0x0138, B:36:0x0142, B:38:0x014a, B:43:0x0154, B:44:0x0165, B:45:0x0176, B:25:0x00d7, B:17:0x00a6, B:8:0x0046), top: B:49:0x0005 }] */
        /* JADX WARN: Code duplicated, block: B:41:0x0151  */
        /* JADX WARN: Code duplicated, block: B:43:0x0154 A[Catch: Exception -> 0x0192, TryCatch #0 {Exception -> 0x0192, blocks: (B:3:0x0005, B:5:0x0037, B:7:0x0043, B:9:0x004b, B:12:0x0090, B:14:0x0096, B:16:0x00a0, B:18:0x00ab, B:22:0x00bb, B:24:0x00c8, B:26:0x00e4, B:28:0x0121, B:33:0x0132, B:46:0x0186, B:34:0x0138, B:36:0x0142, B:38:0x014a, B:43:0x0154, B:44:0x0165, B:45:0x0176, B:25:0x00d7, B:17:0x00a6, B:8:0x0046), top: B:49:0x0005 }] */
        /* JADX WARN: Code duplicated, block: B:44:0x0165 A[Catch: Exception -> 0x0192, TryCatch #0 {Exception -> 0x0192, blocks: (B:3:0x0005, B:5:0x0037, B:7:0x0043, B:9:0x004b, B:12:0x0090, B:14:0x0096, B:16:0x00a0, B:18:0x00ab, B:22:0x00bb, B:24:0x00c8, B:26:0x00e4, B:28:0x0121, B:33:0x0132, B:46:0x0186, B:34:0x0138, B:36:0x0142, B:38:0x014a, B:43:0x0154, B:44:0x0165, B:45:0x0176, B:25:0x00d7, B:17:0x00a6, B:8:0x0046), top: B:49:0x0005 }] */
        /* JADX WARN: Code duplicated, block: B:45:0x0176 A[Catch: Exception -> 0x0192, TryCatch #0 {Exception -> 0x0192, blocks: (B:3:0x0005, B:5:0x0037, B:7:0x0043, B:9:0x004b, B:12:0x0090, B:14:0x0096, B:16:0x00a0, B:18:0x00ab, B:22:0x00bb, B:24:0x00c8, B:26:0x00e4, B:28:0x0121, B:33:0x0132, B:46:0x0186, B:34:0x0138, B:36:0x0142, B:38:0x014a, B:43:0x0154, B:44:0x0165, B:45:0x0176, B:25:0x00d7, B:17:0x00a6, B:8:0x0046), top: B:49:0x0005 }] */
        @Override // in.etuwa.app.ui.base.BaseViewHolder
        public void onBind(final int position) {
            String subject;
            ExamListener examListener;
            super.onBind(position);
            try {
                Object obj = this.this$0.filteredExams.get(position);
                Intrinsics.checkNotNullExpressionValue(obj, "filteredExams[position]");
                final Exam exam = (Exam) obj;
                TextView textView = this.sub;
                boolean z = true;
                String str = (String) CollectionsKt.getOrNull(StringsKt.split$default((CharSequence) exam.getSubject(), new String[]{HelpFormatter.DEFAULT_OPT_PREFIX}, false, 0, 6, (Object) null), 1);
                if (str == null || (subject = StringsKt.trim((CharSequence) str).toString()) == null) {
                    subject = exam.getSubject();
                }
                textView.setText(subject);
                this.semester.setText(exam.getSemester());
                this.title.setText(exam.getTitle());
                this.issueDate.setText(this.this$0.orShort(exam.getStartTime(), HelpFormatter.DEFAULT_LONG_OPT_PREFIX));
                this.lastDate.setText(this.this$0.orShort(exam.getFinishTime(), HelpFormatter.DEFAULT_LONG_OPT_PREFIX));
                if (exam.isDelete() && exam.getCanSubmit() && Intrinsics.areEqual(exam.getStatus(), "SUBMITTED")) {
                    this.deleteBtn.setVisibility(0);
                } else {
                    this.deleteBtn.setVisibility(8);
                }
                this.dwnBtn.setVisibility(exam.getFiles().size() == 0 ? 8 : 0);
                if (Intrinsics.areEqual(exam.getStatus(), "SUBMITTED")) {
                    this.submittedView.setBackgroundColor(Color.rgb(120, 217, 3));
                } else {
                    this.submittedView.setBackgroundColor(Color.rgb(225, 51, 0));
                }
                TextView textView2 = this.deleteBtn;
                final EvaluationModuleAdapter evaluationModuleAdapter = this.this$0;
                textView2.setOnClickListener(new View.OnClickListener() { // from class: in.etuwa.app.ui.evaluation.EvaluationModuleAdapter$ViewHolder$$ExternalSyntheticLambda0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        EvaluationModuleAdapter.ViewHolder.onBind$lambda$0(evaluationModuleAdapter, exam, view);
                    }
                });
                TextView textView3 = this.dwnBtn;
                final EvaluationModuleAdapter evaluationModuleAdapter2 = this.this$0;
                textView3.setOnClickListener(new View.OnClickListener() { // from class: in.etuwa.app.ui.evaluation.EvaluationModuleAdapter$ViewHolder$$ExternalSyntheticLambda1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        EvaluationModuleAdapter.ViewHolder.onBind$lambda$1(exam, evaluationModuleAdapter2, this, view);
                    }
                });
                String strReplace = new Regex("[^A-Za-z0-9.]").replace(StringsKt.substringAfterLast$default(exam.getUploadedFile(), RemoteSettings.FORWARD_SLASH_STRING, (String) null, 2, (Object) null), "");
                if (Intrinsics.areEqual(exam.getStatus(), "SUBMITTED")) {
                    if (exam.getUploadedFile().length() == 0) {
                        this.upBtn.setVisibility(8);
                    } else if (Intrinsics.areEqual(exam.getStatus(), "SUBMITTED")) {
                        examListener = this.this$0.listener;
                        if (examListener != null) {
                            z = false;
                        } else {
                            z = false;
                        }
                        if (z) {
                            this.upBtn.setText("Open Submitted File");
                            this.upBtn.setBackgroundResource(R.drawable.shape_round_corner_fill_inactive);
                        } else {
                            this.upBtn.setText("View Submitted File");
                            this.upBtn.setBackgroundResource(R.drawable.shape_round_corner_fill_dark);
                        }
                    } else {
                        this.upBtn.setText("Submit");
                        this.upBtn.setBackgroundResource(R.drawable.shape_sharp_corner_fill_dark);
                    }
                } else if (Intrinsics.areEqual(exam.getStatus(), "SUBMITTED")) {
                    examListener = this.this$0.listener;
                    if (examListener != null || !examListener.checkFileExistence(strReplace)) {
                        z = false;
                    }
                    if (z) {
                        this.upBtn.setText("Open Submitted File");
                        this.upBtn.setBackgroundResource(R.drawable.shape_round_corner_fill_inactive);
                    } else {
                        this.upBtn.setText("View Submitted File");
                        this.upBtn.setBackgroundResource(R.drawable.shape_round_corner_fill_dark);
                    }
                } else {
                    this.upBtn.setText("Submit");
                    this.upBtn.setBackgroundResource(R.drawable.shape_sharp_corner_fill_dark);
                }
                TextView textView4 = this.upBtn;
                final EvaluationModuleAdapter evaluationModuleAdapter3 = this.this$0;
                textView4.setOnClickListener(new View.OnClickListener() { // from class: in.etuwa.app.ui.evaluation.EvaluationModuleAdapter$ViewHolder$$ExternalSyntheticLambda2
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        EvaluationModuleAdapter.ViewHolder.onBind$lambda$2(exam, evaluationModuleAdapter3, this, position, view);
                    }
                });
            } catch (Exception unused) {
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onBind$lambda$0(EvaluationModuleAdapter this$0, Exam exam, View view) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(exam, "$exam");
            ExamListener examListener = this$0.listener;
            if (examListener != null) {
                examListener.deleteExam(exam.getId());
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onBind$lambda$1(Exam exam, EvaluationModuleAdapter this$0, ViewHolder this$1, View view) {
            Intrinsics.checkNotNullParameter(exam, "$exam");
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(this$1, "this$1");
            if (exam.getCanDownload()) {
                ExamListener examListener = this$0.listener;
                if (examListener != null) {
                    examListener.openDownloadDialog(exam.getFiles());
                    return;
                }
                return;
            }
            TextView dwnBtn = this$1.dwnBtn;
            Intrinsics.checkNotNullExpressionValue(dwnBtn, "dwnBtn");
            ToastExtKt.showInfoToast(dwnBtn, "Student can download exam from start time to the end time only.");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onBind$lambda$2(Exam exam, EvaluationModuleAdapter this$0, ViewHolder this$1, int i, View view) {
            Intrinsics.checkNotNullParameter(exam, "$exam");
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(this$1, "this$1");
            if (!Intrinsics.areEqual(exam.getStatus(), "NOT SUBMITTED")) {
                ExamListener examListener = this$0.listener;
                if (examListener != null) {
                    examListener.downloadFile(exam.getUploadedFile(), i);
                    return;
                }
                return;
            }
            if (exam.getCanSubmit()) {
                ExamListener examListener2 = this$0.listener;
                if (examListener2 != null) {
                    examListener2.onPickDoc(exam.getId());
                    return;
                }
                return;
            }
            TextView upBtn = this$1.upBtn;
            Intrinsics.checkNotNullExpressionValue(upBtn, "upBtn");
            ToastExtKt.showInfoToast(upBtn, "Student can submit exam from start time to the end time only.");
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(BaseViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.onBind(position);
    }

    public final void addItems(ArrayList<Exam> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.exams.clear();
        ArrayList<Exam> arrayList = list;
        this.exams.addAll(arrayList);
        this.filteredExams.clear();
        this.filteredExams.addAll(arrayList);
        notifyDataSetChanged();
    }

    /* JADX WARN: Code duplicated, block: B:20:0x00a8  */
    public final void applyCombinedFilter(String status, String query) {
        boolean z;
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(query, "query");
        this.filteredExams.clear();
        ArrayList arrayList = this.exams;
        if (!StringsKt.isBlank(status)) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (StringsKt.equals(((Exam) obj).getStatus(), status, true)) {
                    arrayList2.add(obj);
                }
            }
            arrayList = arrayList2;
        }
        if (!StringsKt.isBlank(query)) {
            String lowerCase = query.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : arrayList) {
                Exam exam = (Exam) obj2;
                String lowerCase2 = exam.getSubject().toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                String str = lowerCase;
                if (!StringsKt.contains$default((CharSequence) lowerCase2, (CharSequence) str, false, 2, (Object) null)) {
                    String lowerCase3 = exam.getTitle().toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
                    z = StringsKt.contains$default((CharSequence) lowerCase3, (CharSequence) str, false, 2, (Object) null);
                }
                if (z) {
                    arrayList3.add(obj2);
                }
            }
            arrayList = arrayList3;
        }
        this.filteredExams.addAll(arrayList);
        notifyDataSetChanged();
    }

    public final void notifyDataChanged(int position) {
        notifyItemChanged(position);
    }

    public final void setExamListener(EvaluationFragment context) {
        this.listener = context;
    }

    public static /* synthetic */ String orShort$default(EvaluationModuleAdapter evaluationModuleAdapter, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str2 = HelpFormatter.DEFAULT_LONG_OPT_PREFIX;
        }
        return evaluationModuleAdapter.orShort(str, str2);
    }

    public final String orShort(String str, String str2) {
        Intrinsics.checkNotNullParameter(str2, "default");
        String str3 = str;
        return ((str3 == null || StringsKt.isBlank(str3)) || Intrinsics.areEqual(str, "null")) ? str2 : str;
    }
}