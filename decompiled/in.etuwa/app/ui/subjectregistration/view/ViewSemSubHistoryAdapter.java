package in.etuwa.app.ui.subjectregistration.view;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Build;
import android.text.Html;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.content.res.ResourcesCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.itextpdf.styledxmlparser.css.CommonCssConstants;
import in.etuwa.app.R;
import in.etuwa.app.data.model.subjectregistration.SemSubjects;
import in.etuwa.app.data.model.subjectregistration.SemesterList;
import in.etuwa.app.helper.EmptyViewHolder;
import in.etuwa.app.ui.base.BaseViewHolder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ViewSemSubHistoryAdapter.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class ViewSemSubHistoryAdapter extends RecyclerView.Adapter<BaseViewHolder> {
    private Context context;
    private StatusListCallBack listener;
    private final ArrayList<SemesterList> subjectList = new ArrayList<>();

    /* JADX INFO: compiled from: ViewSemSubHistoryAdapter.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lin/etuwa/app/ui/subjectregistration/view/ViewSemSubHistoryAdapter$StatusListCallBack;", "", "app_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public interface StatusListCallBack {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public BaseViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (viewType == 0) {
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_empty_view, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "from(parent.context).inf…mpty_view, parent, false)");
            return new EmptyViewHolder(viewInflate);
        }
        if (viewType == 1) {
            View viewInflate2 = LayoutInflater.from(parent.getContext()).inflate(R.layout.row_view_sem_sub_history, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate2, "from(parent.context)\n   …b_history, parent, false)");
            return new ViewHolder(this, viewInflate2);
        }
        View viewInflate3 = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_empty_view, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate3, "from(parent.context).inf…  false\n                )");
        return new EmptyViewHolder(viewInflate3);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        if (this.subjectList.size() > 0) {
            return this.subjectList.size();
        }
        return 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        return !this.subjectList.isEmpty() ? 1 : 0;
    }

    /* JADX INFO: compiled from: ViewSemSubHistoryAdapter.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\f\u001a\u00020\rH\u0014J\u0010\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0010H\u0017R\u0016\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\n \u0007*\u0004\u0018\u00010\n0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\n \u0007*\u0004\u0018\u00010\n0\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lin/etuwa/app/ui/subjectregistration/view/ViewSemSubHistoryAdapter$ViewHolder;", "Lin/etuwa/app/ui/base/BaseViewHolder;", "itemView", "Landroid/view/View;", "(Lin/etuwa/app/ui/subjectregistration/view/ViewSemSubHistoryAdapter;Landroid/view/View;)V", "mdcSubjectsContainer", "Landroid/widget/LinearLayout;", "kotlin.jvm.PlatformType", "minorSubjectsContainer", "semName", "Landroid/widget/TextView;", "sgpa", "clear", "", "onBind", CommonCssConstants.POSITION, "", "app_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public final class ViewHolder extends BaseViewHolder {
        private final LinearLayout mdcSubjectsContainer;
        private final LinearLayout minorSubjectsContainer;
        private final TextView semName;
        private final TextView sgpa;
        final /* synthetic */ ViewSemSubHistoryAdapter this$0;

        @Override // in.etuwa.app.ui.base.BaseViewHolder
        protected void clear() {
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(ViewSemSubHistoryAdapter viewSemSubHistoryAdapter, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.this$0 = viewSemSubHistoryAdapter;
            this.semName = (TextView) itemView.findViewById(R.id.semester_tv);
            this.sgpa = (TextView) itemView.findViewById(R.id.sgpa_tv);
            this.minorSubjectsContainer = (LinearLayout) itemView.findViewById(R.id.minor_subjects_container);
            this.mdcSubjectsContainer = (LinearLayout) itemView.findViewById(R.id.mdc_subjects_container);
        }

        @Override // in.etuwa.app.ui.base.BaseViewHolder
        public void onBind(int position) {
            int i;
            String string;
            super.onBind(position);
            try {
                Object obj = this.this$0.subjectList.get(position);
                Intrinsics.checkNotNullExpressionValue(obj, "subjectList[position]");
                SemesterList semesterList = (SemesterList) obj;
                this.sgpa.setText(semesterList.getSgpa());
                this.semName.setText("Semester " + semesterList.getSeme_pos());
                this.minorSubjectsContainer.removeAllViews();
                this.mdcSubjectsContainer.removeAllViews();
                Iterator<SemSubjects> it = semesterList.getMinor_subjects().iterator();
                while (true) {
                    i = 1;
                    if (!it.hasNext()) {
                        break;
                    }
                    SemSubjects next = it.next();
                    if (Build.VERSION.SDK_INT >= 24) {
                        String subject_name = next.getSubject_name();
                        if (subject_name == null) {
                            subject_name = "";
                        }
                        string = Html.fromHtml(subject_name, 0).toString();
                    } else {
                        String subject_name2 = next.getSubject_name();
                        if (subject_name2 == null) {
                            subject_name2 = "";
                        }
                        string = Html.fromHtml(subject_name2).toString();
                    }
                    this.minorSubjectsContainer.addView(onBind$createRow(this.this$0, "Subject", string + " (Group " + next.getGroup() + ")"));
                    this.minorSubjectsContainer.addView(onBind$createRow(this.this$0, "Mark", next.getMark()));
                    View view = new View(this.this$0.context);
                    ViewSemSubHistoryAdapter viewSemSubHistoryAdapter = this.this$0;
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, viewSemSubHistoryAdapter.dpToPx(1));
                    layoutParams.setMargins(viewSemSubHistoryAdapter.dpToPx(15), viewSemSubHistoryAdapter.dpToPx(5), viewSemSubHistoryAdapter.dpToPx(15), viewSemSubHistoryAdapter.dpToPx(10));
                    view.setLayoutParams(layoutParams);
                    view.setBackgroundColor(Color.parseColor("#2077C9"));
                    this.minorSubjectsContainer.addView(view);
                }
                for (SemSubjects semSubjects : semesterList.getMdc_subjects()) {
                    this.mdcSubjectsContainer.addView(onBind$createRow$10(this.this$0, "Subject", semSubjects.getSubject_name() + " (Group " + semSubjects.getGroup() + ")"));
                    this.mdcSubjectsContainer.addView(onBind$createRow$10(this.this$0, "Mark", semSubjects.getMark()));
                    View view2 = new View(this.this$0.context);
                    ViewSemSubHistoryAdapter viewSemSubHistoryAdapter2 = this.this$0;
                    LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, viewSemSubHistoryAdapter2.dpToPx(i));
                    layoutParams2.setMargins(viewSemSubHistoryAdapter2.dpToPx(15), viewSemSubHistoryAdapter2.dpToPx(5), viewSemSubHistoryAdapter2.dpToPx(15), viewSemSubHistoryAdapter2.dpToPx(10));
                    view2.setLayoutParams(layoutParams2);
                    view2.setBackgroundColor(Color.parseColor("#2077C9"));
                    this.mdcSubjectsContainer.addView(view2);
                    i = 1;
                }
            } catch (Exception unused) {
                System.out.println((Object) "");
            }
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code duplicated, block: B:23:0x00d7  */
        private static final LinearLayout onBind$createRow(ViewSemSubHistoryAdapter viewSemSubHistoryAdapter, String str, String str2) {
            int color;
            LinearLayout linearLayout = new LinearLayout(viewSemSubHistoryAdapter.context);
            linearLayout.setOrientation(0);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
            layoutParams.setMargins(0, 4, 0, 4);
            linearLayout.setLayoutParams(layoutParams);
            Context context = viewSemSubHistoryAdapter.context;
            Intrinsics.checkNotNull(context);
            Typeface font = ResourcesCompat.getFont(context, R.font.poppins_regular);
            TextView textView = new TextView(viewSemSubHistoryAdapter.context);
            textView.setText(str);
            textView.setTextSize(14.0f);
            textView.setTypeface(font);
            Context context2 = textView.getContext();
            Intrinsics.checkNotNull(context2);
            textView.setTextColor(ContextCompat.getColor(context2, R.color.colorBlack));
            textView.setLayoutParams(new LinearLayout.LayoutParams(0, -2, 1.0f));
            TextView textView2 = new TextView(viewSemSubHistoryAdapter.context);
            textView2.setText(str2);
            textView2.setTextSize(14.0f);
            textView2.setTypeface(font);
            textView2.setLayoutParams(new LinearLayout.LayoutParams(0, -2, 1.0f));
            if (Intrinsics.areEqual(str, "Status")) {
                String upperCase = str2.toUpperCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                switch (upperCase) {
                    case "APPLIED":
                        color = Color.parseColor("#2196F3");
                        break;
                    case "PENDING":
                        color = Color.parseColor("#FFC107");
                        break;
                    case "REJECTED":
                        color = Color.parseColor("#F44336");
                        break;
                    case "APPROVED":
                        color = Color.parseColor("#4CAF50");
                        break;
                    default:
                        Context context3 = textView2.getContext();
                        Intrinsics.checkNotNull(context3);
                        color = ContextCompat.getColor(context3, R.color.colorBlack);
                        break;
                }
                textView2.setTextColor(color);
            } else {
                Context context4 = textView2.getContext();
                Intrinsics.checkNotNull(context4);
                textView2.setTextColor(ContextCompat.getColor(context4, R.color.colorBlack));
            }
            linearLayout.addView(textView);
            linearLayout.addView(textView2);
            return linearLayout;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code duplicated, block: B:23:0x00d7  */
        private static final LinearLayout onBind$createRow$10(ViewSemSubHistoryAdapter viewSemSubHistoryAdapter, String str, String str2) {
            int color;
            LinearLayout linearLayout = new LinearLayout(viewSemSubHistoryAdapter.context);
            linearLayout.setOrientation(0);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
            layoutParams.setMargins(0, 4, 0, 4);
            linearLayout.setLayoutParams(layoutParams);
            Context context = viewSemSubHistoryAdapter.context;
            Intrinsics.checkNotNull(context);
            Typeface font = ResourcesCompat.getFont(context, R.font.poppins_regular);
            TextView textView = new TextView(viewSemSubHistoryAdapter.context);
            textView.setText(str);
            textView.setTextSize(14.0f);
            textView.setTypeface(font);
            Context context2 = textView.getContext();
            Intrinsics.checkNotNull(context2);
            textView.setTextColor(ContextCompat.getColor(context2, R.color.colorBlack));
            textView.setLayoutParams(new LinearLayout.LayoutParams(0, -2, 1.0f));
            TextView textView2 = new TextView(viewSemSubHistoryAdapter.context);
            textView2.setText(str2);
            textView2.setTextSize(14.0f);
            textView2.setTypeface(font);
            textView2.setLayoutParams(new LinearLayout.LayoutParams(0, -2, 1.0f));
            if (Intrinsics.areEqual(str, "Status")) {
                String upperCase = str2.toUpperCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                switch (upperCase) {
                    case "APPLIED":
                        color = Color.parseColor("#2196F3");
                        break;
                    case "PENDING":
                        color = Color.parseColor("#FFC107");
                        break;
                    case "REJECTED":
                        color = Color.parseColor("#F44336");
                        break;
                    case "APPROVED":
                        color = Color.parseColor("#4CAF50");
                        break;
                    default:
                        Context context3 = textView2.getContext();
                        Intrinsics.checkNotNull(context3);
                        color = ContextCompat.getColor(context3, R.color.colorBlack);
                        break;
                }
                textView2.setTextColor(color);
            } else {
                Context context4 = textView2.getContext();
                Intrinsics.checkNotNull(context4);
                textView2.setTextColor(ContextCompat.getColor(context4, R.color.colorBlack));
            }
            linearLayout.addView(textView);
            linearLayout.addView(textView2);
            return linearLayout;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(BaseViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.onBind(position);
    }

    public final void addItems(ArrayList<SemesterList> list, Context context) {
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(context, "context");
        this.subjectList.clear();
        this.subjectList.addAll(list);
        this.context = context;
        notifyDataSetChanged();
    }

    public final void setSubjectListCallBack(ViewSubjectRegistrationDialog context) {
        this.listener = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int dpToPx(int dp) {
        Context context = this.context;
        Intrinsics.checkNotNull(context);
        return (int) TypedValue.applyDimension(1, dp, context.getResources().getDisplayMetrics());
    }
}