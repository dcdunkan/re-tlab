package in.etuwa.app.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import in.etuwa.app.R;

/* JADX INFO: loaded from: classes3.dex */
public final class RowStudentLeaveBinding implements ViewBinding {
    private final CardView rootView;
    public final TextView studentLeaveCreatedAt;
    public final TextView studentLeaveDateFrom;
    public final TextView studentLeaveDateTo;
    public final TextView studentLeaveReason;
    public final TextView studentLeaveStatus;
    public final TextView studentLeaveTypeBadge;
    public final View studentLeaveViewSide;

    private RowStudentLeaveBinding(CardView rootView, TextView studentLeaveCreatedAt, TextView studentLeaveDateFrom, TextView studentLeaveDateTo, TextView studentLeaveReason, TextView studentLeaveStatus, TextView studentLeaveTypeBadge, View studentLeaveViewSide) {
        this.rootView = rootView;
        this.studentLeaveCreatedAt = studentLeaveCreatedAt;
        this.studentLeaveDateFrom = studentLeaveDateFrom;
        this.studentLeaveDateTo = studentLeaveDateTo;
        this.studentLeaveReason = studentLeaveReason;
        this.studentLeaveStatus = studentLeaveStatus;
        this.studentLeaveTypeBadge = studentLeaveTypeBadge;
        this.studentLeaveViewSide = studentLeaveViewSide;
    }

    @Override // androidx.viewbinding.ViewBinding
    public CardView getRoot() {
        return this.rootView;
    }

    public static RowStudentLeaveBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static RowStudentLeaveBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.row_student_leave, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static RowStudentLeaveBinding bind(View rootView) {
        View viewFindChildViewById;
        int i = R.id.student_leave_created_at;
        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
        if (textView != null) {
            i = R.id.student_leave_date_from;
            TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
            if (textView2 != null) {
                i = R.id.student_leave_date_to;
                TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                if (textView3 != null) {
                    i = R.id.student_leave_reason;
                    TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, i);
                    if (textView4 != null) {
                        i = R.id.student_leave_status;
                        TextView textView5 = (TextView) ViewBindings.findChildViewById(rootView, i);
                        if (textView5 != null) {
                            i = R.id.student_leave_type_badge;
                            TextView textView6 = (TextView) ViewBindings.findChildViewById(rootView, i);
                            if (textView6 != null && (viewFindChildViewById = ViewBindings.findChildViewById(rootView, (i = R.id.student_leave_view_side))) != null) {
                                return new RowStudentLeaveBinding((CardView) rootView, textView, textView2, textView3, textView4, textView5, textView6, viewFindChildViewById);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}