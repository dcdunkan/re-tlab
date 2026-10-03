package in.etuwa.app.ui.profile.coursesattended;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.itextpdf.styledxmlparser.css.CommonCssConstants;
import in.etuwa.app.R;
import in.etuwa.app.data.model.profileasiet.coursesattended.CoursesAttended;
import in.etuwa.app.helper.EmptyViewHolder;
import in.etuwa.app.ui.base.BaseViewHolder;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CoursesAttendedAdapter.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class CoursesAttendedAdapter extends RecyclerView.Adapter<BaseViewHolder> {
    private final ArrayList<CoursesAttended> coursesAttended = new ArrayList<>();
    private CoursesListener listener;

    /* JADX INFO: compiled from: CoursesAttendedAdapter.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005H&J\u0018\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0005H&J@\u0010\f\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0005H&¨\u0006\u0013"}, d2 = {"Lin/etuwa/app/ui/profile/coursesattended/CoursesAttendedAdapter$CoursesListener;", "", "checkFileExistence", "", "fileName", "", "deleteBtnClicked", "", "id", "downloadFile", "url", CommonCssConstants.POSITION, "editBtnClicked", "name", "organised", TypedValues.TransitionType.S_DURATION, "achievements", "fromDate", "toDate", "app_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public interface CoursesListener {
        boolean checkFileExistence(String fileName);

        void deleteBtnClicked(String id);

        void downloadFile(String url, String position);

        void editBtnClicked(String id, String name, String organised, String duration, String achievements, String fromDate, String toDate);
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
            View viewInflate2 = LayoutInflater.from(parent.getContext()).inflate(R.layout.row_courses_attended, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate2, "from(parent.context)\n   …_attended, parent, false)");
            return new ViewHolder(this, viewInflate2);
        }
        View viewInflate3 = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_empty_view, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate3, "from(parent.context).inf…  false\n                )");
        return new EmptyViewHolder(viewInflate3);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        if (this.coursesAttended.size() > 0) {
            return this.coursesAttended.size();
        }
        return 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        return !this.coursesAttended.isEmpty() ? 1 : 0;
    }

    /* JADX INFO: compiled from: CoursesAttendedAdapter.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0011\u001a\u00020\u0012H\u0014J\u0010\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0015H\u0016R\u0016\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\f\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\r\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000e\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000f\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0010\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lin/etuwa/app/ui/profile/coursesattended/CoursesAttendedAdapter$ViewHolder;", "Lin/etuwa/app/ui/base/BaseViewHolder;", "itemView", "Landroid/view/View;", "(Lin/etuwa/app/ui/profile/coursesattended/CoursesAttendedAdapter;Landroid/view/View;)V", "academicYear", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "achievements", "deleteBtn", "durationTv", "editBtn", "fromDate", "organisedBy", "title", "toDate", "viewBtn", "clear", "", "onBind", CommonCssConstants.POSITION, "", "app_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public final class ViewHolder extends BaseViewHolder {
        private final TextView academicYear;
        private final TextView achievements;
        private final TextView deleteBtn;
        private final TextView durationTv;
        private final TextView editBtn;
        private final TextView fromDate;
        private final TextView organisedBy;
        final /* synthetic */ CoursesAttendedAdapter this$0;
        private final TextView title;
        private final TextView toDate;
        private final TextView viewBtn;

        @Override // in.etuwa.app.ui.base.BaseViewHolder
        protected void clear() {
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(CoursesAttendedAdapter coursesAttendedAdapter, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.this$0 = coursesAttendedAdapter;
            this.title = (TextView) itemView.findViewById(R.id.title_tv);
            this.organisedBy = (TextView) itemView.findViewById(R.id.organised_by);
            this.fromDate = (TextView) itemView.findViewById(R.id.from_date);
            this.toDate = (TextView) itemView.findViewById(R.id.to_date_tv);
            this.durationTv = (TextView) itemView.findViewById(R.id.duration_tv);
            this.achievements = (TextView) itemView.findViewById(R.id.achievements_tv);
            this.academicYear = (TextView) itemView.findViewById(R.id.academic_tv);
            this.viewBtn = (TextView) itemView.findViewById(R.id.view_btn_hr);
            this.editBtn = (TextView) itemView.findViewById(R.id.edit_btn);
            this.deleteBtn = (TextView) itemView.findViewById(R.id.delete_btn);
        }

        @Override // in.etuwa.app.ui.base.BaseViewHolder
        public void onBind(int position) {
            super.onBind(position);
            try {
                Object obj = this.this$0.coursesAttended.get(position);
                Intrinsics.checkNotNullExpressionValue(obj, "coursesAttended[position]");
                final CoursesAttended coursesAttended = (CoursesAttended) obj;
                this.title.setText(coursesAttended.getName());
                this.organisedBy.setText(coursesAttended.getOrganized_by());
                this.fromDate.setText(coursesAttended.getFrom_date());
                this.toDate.setText(coursesAttended.getTo_date());
                this.durationTv.setText(coursesAttended.getDuration());
                this.achievements.setText(coursesAttended.getAchievements());
                this.academicYear.setText(coursesAttended.getYear());
                if (Intrinsics.areEqual(coursesAttended.getFile(), "")) {
                    this.viewBtn.setVisibility(4);
                } else {
                    this.viewBtn.setVisibility(0);
                }
                TextView textView = this.viewBtn;
                if (textView != null) {
                    final CoursesAttendedAdapter coursesAttendedAdapter = this.this$0;
                    textView.setOnClickListener(new View.OnClickListener() { // from class: in.etuwa.app.ui.profile.coursesattended.CoursesAttendedAdapter$ViewHolder$$ExternalSyntheticLambda0
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            CoursesAttendedAdapter.ViewHolder.onBind$lambda$0(coursesAttendedAdapter, coursesAttended, view);
                        }
                    });
                }
                TextView textView2 = this.editBtn;
                if (textView2 != null) {
                    final CoursesAttendedAdapter coursesAttendedAdapter2 = this.this$0;
                    textView2.setOnClickListener(new View.OnClickListener() { // from class: in.etuwa.app.ui.profile.coursesattended.CoursesAttendedAdapter$ViewHolder$$ExternalSyntheticLambda1
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            CoursesAttendedAdapter.ViewHolder.onBind$lambda$1(coursesAttendedAdapter2, coursesAttended, view);
                        }
                    });
                }
                TextView textView3 = this.deleteBtn;
                if (textView3 != null) {
                    final CoursesAttendedAdapter coursesAttendedAdapter3 = this.this$0;
                    textView3.setOnClickListener(new View.OnClickListener() { // from class: in.etuwa.app.ui.profile.coursesattended.CoursesAttendedAdapter$ViewHolder$$ExternalSyntheticLambda2
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            CoursesAttendedAdapter.ViewHolder.onBind$lambda$2(coursesAttendedAdapter3, coursesAttended, view);
                        }
                    });
                }
            } catch (Exception unused) {
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onBind$lambda$0(CoursesAttendedAdapter this$0, CoursesAttended coursesAttended, View view) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(coursesAttended, "$coursesAttended");
            CoursesListener coursesListener = this$0.listener;
            if (coursesListener != null) {
                coursesListener.downloadFile(coursesAttended.getFile(), coursesAttended.getFile());
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onBind$lambda$1(CoursesAttendedAdapter this$0, CoursesAttended coursesAttended, View view) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(coursesAttended, "$coursesAttended");
            CoursesListener coursesListener = this$0.listener;
            if (coursesListener != null) {
                coursesListener.editBtnClicked(coursesAttended.getId(), coursesAttended.getName(), coursesAttended.getOrganized_by(), coursesAttended.getDuration(), coursesAttended.getAchievements(), coursesAttended.getFrom_date(), coursesAttended.getTo_date());
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onBind$lambda$2(CoursesAttendedAdapter this$0, CoursesAttended coursesAttended, View view) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(coursesAttended, "$coursesAttended");
            CoursesListener coursesListener = this$0.listener;
            if (coursesListener != null) {
                coursesListener.deleteBtnClicked(coursesAttended.getId());
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(BaseViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.onBind(position);
    }

    public final void addItems(ArrayList<CoursesAttended> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.coursesAttended.clear();
        this.coursesAttended.addAll(list);
        notifyDataSetChanged();
    }

    public final void setCoursesListener(CoursesAttendedFragment context) {
        this.listener = context;
    }
}