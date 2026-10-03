package in.etuwa.app.ui.leave.student;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.app.NotificationCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.itextpdf.styledxmlparser.css.CommonCssConstants;
import in.etuwa.app.R;
import in.etuwa.app.data.model.leave.student.StudentLeave;
import in.etuwa.app.helper.EmptyViewHolder;
import in.etuwa.app.ui.base.BaseViewHolder;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StudentLeaveAdapter.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class StudentLeaveAdapter extends RecyclerView.Adapter<BaseViewHolder> {
    public static final String LEAVE_TYPE_ADVANCE = "1";
    public static final String LEAVE_TYPE_NORMAL = "2";
    private final ArrayList<StudentLeave> leaves = new ArrayList<>();

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public BaseViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (viewType == 0) {
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_empty_view, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "from(parent.context).inf…mpty_view, parent, false)");
            return new EmptyViewHolder(viewInflate);
        }
        if (viewType == 1) {
            View viewInflate2 = LayoutInflater.from(parent.getContext()).inflate(R.layout.row_student_leave, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate2, "from(parent.context)\n   …ent_leave, parent, false)");
            return new ViewHolder(this, viewInflate2);
        }
        View viewInflate3 = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_empty_view, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate3, "from(parent.context).inf…  false\n                )");
        return new EmptyViewHolder(viewInflate3);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        if (this.leaves.size() > 0) {
            return this.leaves.size();
        }
        return 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        return !this.leaves.isEmpty() ? 1 : 0;
    }

    /* JADX INFO: compiled from: StudentLeaveAdapter.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\r\u001a\u00020\u000eH\u0014J\u0010\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lin/etuwa/app/ui/leave/student/StudentLeaveAdapter$ViewHolder;", "Lin/etuwa/app/ui/base/BaseViewHolder;", "itemView", "Landroid/view/View;", "(Lin/etuwa/app/ui/leave/student/StudentLeaveAdapter;Landroid/view/View;)V", "createdAt", "Landroid/widget/TextView;", "dFrom", "dTo", "reason", "side", NotificationCompat.CATEGORY_STATUS, "typeBadge", "clear", "", "onBind", CommonCssConstants.POSITION, "", "app_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public final class ViewHolder extends BaseViewHolder {
        private final TextView createdAt;
        private final TextView dFrom;
        private final TextView dTo;
        private final TextView reason;
        private final View side;
        private final TextView status;
        final /* synthetic */ StudentLeaveAdapter this$0;
        private final TextView typeBadge;

        @Override // in.etuwa.app.ui.base.BaseViewHolder
        protected void clear() {
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(StudentLeaveAdapter studentLeaveAdapter, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.this$0 = studentLeaveAdapter;
            View viewFindViewById = itemView.findViewById(R.id.student_leave_reason);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "itemView.findViewById(R.id.student_leave_reason)");
            this.reason = (TextView) viewFindViewById;
            View viewFindViewById2 = itemView.findViewById(R.id.student_leave_type_badge);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "itemView.findViewById(R.…student_leave_type_badge)");
            this.typeBadge = (TextView) viewFindViewById2;
            View viewFindViewById3 = itemView.findViewById(R.id.student_leave_date_from);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "itemView.findViewById(R.….student_leave_date_from)");
            this.dFrom = (TextView) viewFindViewById3;
            View viewFindViewById4 = itemView.findViewById(R.id.student_leave_date_to);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "itemView.findViewById(R.id.student_leave_date_to)");
            this.dTo = (TextView) viewFindViewById4;
            View viewFindViewById5 = itemView.findViewById(R.id.student_leave_created_at);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "itemView.findViewById(R.…student_leave_created_at)");
            this.createdAt = (TextView) viewFindViewById5;
            View viewFindViewById6 = itemView.findViewById(R.id.student_leave_status);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "itemView.findViewById(R.id.student_leave_status)");
            this.status = (TextView) viewFindViewById6;
            View viewFindViewById7 = itemView.findViewById(R.id.student_leave_view_side);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "itemView.findViewById(R.….student_leave_view_side)");
            this.side = viewFindViewById7;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code duplicated, block: B:44:0x012d  */
        /* JADX WARN: Code duplicated, block: B:48:0x0136  */
        /* JADX WARN: Code duplicated, block: B:52:0x013f  */
        /* JADX WARN: Code duplicated, block: B:62:0x015a  */
        /* JADX WARN: Code duplicated, block: B:66:0x0163  */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        @Override // in.etuwa.app.ui.base.BaseViewHolder
        public void onBind(int position) {
            String status;
            super.onBind(position);
            try {
                Object obj = this.this$0.leaves.get(position);
                Intrinsics.checkNotNullExpressionValue(obj, "leaves[position]");
                StudentLeave studentLeave = (StudentLeave) obj;
                this.reason.setText(studentLeave.getReason());
                this.dFrom.setText(studentLeave.getStartDate());
                this.dTo.setText(studentLeave.getEndDate());
                this.status.setText(studentLeave.getStatus());
                boolean z = true;
                if (studentLeave.getCreateTime().length() > 0) {
                    this.createdAt.setText("Applied on: " + studentLeave.getCreateTime());
                    this.createdAt.setVisibility(0);
                } else {
                    this.createdAt.setVisibility(8);
                }
                String type = studentLeave.getType();
                if (Intrinsics.areEqual(type, StudentLeaveAdapter.LEAVE_TYPE_ADVANCE)) {
                    this.typeBadge.setText(this.itemView.getContext().getString(R.string.advance_leave));
                    this.typeBadge.setVisibility(0);
                } else if (Intrinsics.areEqual(type, "2")) {
                    this.typeBadge.setText(this.itemView.getContext().getString(R.string.normal_leave));
                    this.typeBadge.setVisibility(0);
                } else {
                    if (studentLeave.getType().length() <= 0) {
                        z = false;
                    }
                    if (z) {
                        this.typeBadge.setText(studentLeave.getType());
                        this.typeBadge.setVisibility(0);
                    } else {
                        this.typeBadge.setVisibility(8);
                    }
                }
                switch (studentLeave.getStatus()) {
                    case "Cancelled":
                        status = "Cancelled";
                        break;
                    case "Rejected":
                        status = "Rejected";
                        break;
                    case "Canceled":
                        status = "Cancelled";
                        break;
                    case "0":
                        status = "Rejected";
                        break;
                    case "1":
                        status = "Applied";
                        break;
                    case "2":
                        status = "Approved";
                        break;
                    case "3":
                        status = "Attendance Added";
                        break;
                    case "Applied":
                        status = "Applied";
                        break;
                    case "Approved":
                        status = "Approved";
                        break;
                    case "Attendance Added":
                        status = "Attendance Added";
                        break;
                    case "Granted":
                        status = "Approved";
                        break;
                    default:
                        status = studentLeave.getStatus();
                        break;
                }
                this.status.setText(status);
                switch (status.hashCode()) {
                    case -1814410959:
                        if (status.equals("Cancelled")) {
                            this.side.setBackgroundColor(Color.parseColor("#757575"));
                            this.status.setTextColor(Color.parseColor("#757575"));
                            return;
                        }
                        break;
                    case -543852386:
                        if (status.equals("Rejected")) {
                            this.side.setBackgroundColor(Color.parseColor("#c51212"));
                            this.status.setTextColor(Color.parseColor("#c51212"));
                            return;
                        }
                        break;
                    case 871417949:
                        if (status.equals("Applied")) {
                            this.side.setBackgroundColor(Color.parseColor("#0952B5"));
                            this.status.setTextColor(Color.parseColor("#0952B5"));
                            return;
                        }
                        break;
                    case 1249888983:
                        if (status.equals("Approved")) {
                            this.side.setBackgroundColor(Color.parseColor("#286718"));
                            this.status.setTextColor(Color.parseColor("#286718"));
                            return;
                        }
                        break;
                    case 1909758217:
                        if (status.equals("Attendance Added")) {
                            this.side.setBackgroundColor(Color.parseColor("#E74C3C"));
                            this.status.setTextColor(Color.parseColor("#E74C3C"));
                            return;
                        }
                        break;
                }
                this.side.setBackgroundColor(Color.parseColor("#0952B5"));
                this.status.setTextColor(Color.parseColor("#0952B5"));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(BaseViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.onBind(position);
    }

    public final void addItems(ArrayList<StudentLeave> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.leaves.clear();
        this.leaves.addAll(list);
        notifyDataSetChanged();
    }
}