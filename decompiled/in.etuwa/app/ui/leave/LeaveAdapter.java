package in.etuwa.app.ui.leave;

import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;
import com.itextpdf.styledxmlparser.css.CommonCssConstants;
import in.etuwa.app.ui.leave.duty.directapply.DirectApplyFragment;
import in.etuwa.app.ui.leave.medical.MedicalFragment;
import in.etuwa.app.ui.leave.student.StudentLeaveFragment;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LeaveAdapter.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class LeaveAdapter extends FragmentStatePagerAdapter {
    private final String[] heading;
    private final boolean isStudentLeave;

    @Override // androidx.fragment.app.FragmentStatePagerAdapter, androidx.viewpager.widget.PagerAdapter
    public void destroyItem(ViewGroup container, int position, Object object) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(object, "object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LeaveAdapter(FragmentManager fm, boolean z) {
        String[] strArr;
        super(fm, 1);
        Intrinsics.checkNotNullParameter(fm, "fm");
        this.isStudentLeave = z;
        if (z) {
            strArr = new String[]{"Medical Leave", "Duty Leave", "Student Leave"};
        } else {
            strArr = new String[]{"Medical Leave", "Duty Leave"};
        }
        this.heading = strArr;
    }

    public /* synthetic */ LeaveAdapter(FragmentManager fragmentManager, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(fragmentManager, (i & 2) != 0 ? false : z);
    }

    public final String[] getHeading() {
        return this.heading;
    }

    @Override // androidx.fragment.app.FragmentStatePagerAdapter
    public Fragment getItem(int position) {
        Fragment fragment = new Fragment();
        if (position == 0) {
            return MedicalFragment.INSTANCE.newInstance();
        }
        if (position != 1) {
            return position != 2 ? fragment : StudentLeaveFragment.INSTANCE.newInstance();
        }
        return DirectApplyFragment.INSTANCE.newInstance();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        return this.heading.length;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public CharSequence getPageTitle(int position) {
        return this.heading[position];
    }
}