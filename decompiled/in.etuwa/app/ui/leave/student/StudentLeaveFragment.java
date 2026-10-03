package in.etuwa.app.ui.leave.student;

import android.content.ComponentCallbacks;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.itextpdf.svg.SvgConstants;
import in.etuwa.app.data.model.leave.student.StudentLeave;
import in.etuwa.app.databinding.StudentLeaveFragmentBinding;
import in.etuwa.app.ui.base.BaseFragment;
import in.etuwa.app.ui.leave.student.apply.ApplyStudentLeaveDialog;
import in.etuwa.app.utils.RecycleExtKt;
import in.etuwa.app.utils.Resource;
import in.etuwa.app.utils.Status;
import in.etuwa.app.utils.ToastExtKt;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.androidx.viewmodel.ext.android.GetViewModelFactoryKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.scope.Scope;

/* JADX INFO: compiled from: StudentLeaveFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class StudentLeaveFragment extends BaseFragment implements ApplyStudentLeaveDialog.AddStudentLeaveCallBack {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private StudentLeaveFragmentBinding _binding;

    /* JADX INFO: renamed from: adapter$delegate, reason: from kotlin metadata */
    private final Lazy adapter;

    /* JADX INFO: renamed from: studentLeaveViewModel$delegate, reason: from kotlin metadata */
    private final Lazy studentLeaveViewModel;

    /* JADX INFO: compiled from: StudentLeaveFragment.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Status.values().length];
            try {
                iArr[Status.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Status.LOADING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Status.ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Status.EXCEPTION.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @JvmStatic
    public static final StudentLeaveFragment newInstance() {
        return INSTANCE.newInstance();
    }

    @Override // in.etuwa.app.ui.base.BaseFragment
    protected void hideProgress() {
    }

    @Override // in.etuwa.app.ui.base.BaseFragment
    protected void showProgress() {
    }

    public StudentLeaveFragment() {
        final StudentLeaveFragment studentLeaveFragment = this;
        final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: in.etuwa.app.ui.leave.student.StudentLeaveFragment$special$$inlined$viewModel$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return studentLeaveFragment;
            }
        };
        final Scope koinScope = AndroidKoinScopeExtKt.getKoinScope(studentLeaveFragment);
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.studentLeaveViewModel = FragmentViewModelLazyKt.createViewModelLazy(studentLeaveFragment, Reflection.getOrCreateKotlinClass(StudentLeaveViewModel.class), new Function0<ViewModelStore>() { // from class: in.etuwa.app.ui.leave.student.StudentLeaveFragment$special$$inlined$viewModel$default$3
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStore invoke() {
                ViewModelStore viewModelStore = ((ViewModelStoreOwner) function0.invoke()).getViewModelStore();
                Intrinsics.checkNotNullExpressionValue(viewModelStore, "ownerProducer().viewModelStore");
                return viewModelStore;
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: in.etuwa.app.ui.leave.student.StudentLeaveFragment$special$$inlined$viewModel$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                return GetViewModelFactoryKt.getViewModelFactory((ViewModelStoreOwner) function0.invoke(), Reflection.getOrCreateKotlinClass(StudentLeaveViewModel.class), qualifier, b, null, koinScope);
            }
        });
        final StudentLeaveFragment studentLeaveFragment2 = this;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        final byte b2 = 0 == true ? 1 : 0;
        final byte b3 = 0 == true ? 1 : 0;
        this.adapter = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new Function0<StudentLeaveAdapter>() { // from class: in.etuwa.app.ui.leave.student.StudentLeaveFragment$special$$inlined$inject$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [in.etuwa.app.ui.leave.student.StudentLeaveAdapter, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final StudentLeaveAdapter invoke() {
                ComponentCallbacks componentCallbacks = studentLeaveFragment2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(StudentLeaveAdapter.class), b2, b3);
            }
        });
    }

    private final StudentLeaveViewModel getStudentLeaveViewModel() {
        return (StudentLeaveViewModel) this.studentLeaveViewModel.getValue();
    }

    private final StudentLeaveAdapter getAdapter() {
        return (StudentLeaveAdapter) this.adapter.getValue();
    }

    /* JADX INFO: renamed from: getBinding, reason: from getter */
    private final StudentLeaveFragmentBinding get_binding() {
        return this._binding;
    }

    /* JADX INFO: compiled from: StudentLeaveFragment.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0007¨\u0006\u0005"}, d2 = {"Lin/etuwa/app/ui/leave/student/StudentLeaveFragment$Companion;", "", "()V", "newInstance", "Lin/etuwa/app/ui/leave/student/StudentLeaveFragment;", "app_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final StudentLeaveFragment newInstance() {
            return new StudentLeaveFragment();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this._binding = StudentLeaveFragmentBinding.inflate(inflater, container, false);
        StudentLeaveFragmentBinding studentLeaveFragmentBinding = get_binding();
        if (studentLeaveFragmentBinding != null) {
            studentLeaveFragmentBinding.setStudentLeaveViewModel(getStudentLeaveViewModel());
        }
        StudentLeaveFragmentBinding studentLeaveFragmentBinding2 = get_binding();
        if (studentLeaveFragmentBinding2 != null) {
            studentLeaveFragmentBinding2.setLifecycleOwner(getViewLifecycleOwner());
        }
        StudentLeaveFragmentBinding studentLeaveFragmentBinding3 = get_binding();
        if (studentLeaveFragmentBinding3 != null) {
            return studentLeaveFragmentBinding3.getRoot();
        }
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        setUp();
    }

    @Override // in.etuwa.app.ui.base.BaseFragment
    protected void setUp() {
        SwipeRefreshLayout swipeRefreshLayout;
        FloatingActionButton floatingActionButton;
        hideBaseView();
        StudentLeaveFragmentBinding studentLeaveFragmentBinding = get_binding();
        RecyclerView recyclerView = studentLeaveFragmentBinding != null ? studentLeaveFragmentBinding.rvStudentLeave : null;
        if (recyclerView != null) {
            recyclerView.setAdapter(getAdapter());
        }
        listenResponse();
        StudentLeaveFragmentBinding studentLeaveFragmentBinding2 = get_binding();
        if (studentLeaveFragmentBinding2 != null && (floatingActionButton = studentLeaveFragmentBinding2.fabAddLeave) != null) {
            floatingActionButton.setOnClickListener(new View.OnClickListener() { // from class: in.etuwa.app.ui.leave.student.StudentLeaveFragment$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    StudentLeaveFragment.setUp$lambda$0(this.f$0, view);
                }
            });
        }
        StudentLeaveFragmentBinding studentLeaveFragmentBinding3 = get_binding();
        if (studentLeaveFragmentBinding3 == null || (swipeRefreshLayout = studentLeaveFragmentBinding3.swipeLayout) == null) {
            return;
        }
        swipeRefreshLayout.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() { // from class: in.etuwa.app.ui.leave.student.StudentLeaveFragment$$ExternalSyntheticLambda1
            @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.OnRefreshListener
            public final void onRefresh() {
                StudentLeaveFragment.setUp$lambda$1(this.f$0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUp$lambda$0(StudentLeaveFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        FragmentManager childFragmentManager = this$0.getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "childFragmentManager");
        ApplyStudentLeaveDialog applyStudentLeaveDialogNewInstance = ApplyStudentLeaveDialog.INSTANCE.newInstance();
        applyStudentLeaveDialogNewInstance.setAddStudentLeaveCallBack(this$0);
        applyStudentLeaveDialogNewInstance.show(childFragmentManager, (String) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUp$lambda$1(StudentLeaveFragment this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.getStudentLeaveViewModel().getLeave();
        StudentLeaveFragmentBinding studentLeaveFragmentBinding = this$0.get_binding();
        SwipeRefreshLayout swipeRefreshLayout = studentLeaveFragmentBinding != null ? studentLeaveFragmentBinding.swipeLayout : null;
        if (swipeRefreshLayout == null) {
            return;
        }
        swipeRefreshLayout.setRefreshing(false);
    }

    private final void listenResponse() {
        getStudentLeaveViewModel().getResponse().observe(getViewLifecycleOwner(), new Observer() { // from class: in.etuwa.app.ui.leave.student.StudentLeaveFragment$$ExternalSyntheticLambda2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                StudentLeaveFragment.listenResponse$lambda$3(this.f$0, (Resource) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void listenResponse$lambda$3(StudentLeaveFragment this$0, Resource resource) {
        RecyclerView recyclerView;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        int i = WhenMappings.$EnumSwitchMapping$0[resource.getStatus().ordinal()];
        if (i == 1) {
            this$0.hideProgress();
            ArrayList<StudentLeave> arrayList = (ArrayList) resource.getData();
            if (arrayList != null) {
                this$0.showBaseView();
                this$0.getAdapter().addItems(arrayList);
                return;
            }
            return;
        }
        if (i == 2) {
            this$0.showProgress();
            return;
        }
        if (i == 3) {
            this$0.hideProgress();
            this$0.showBaseView();
            return;
        }
        if (i != 4) {
            return;
        }
        this$0.hideProgress();
        this$0.showBaseView();
        StudentLeaveFragmentBinding studentLeaveFragmentBinding = this$0.get_binding();
        if (studentLeaveFragmentBinding == null || (recyclerView = studentLeaveFragmentBinding.rvStudentLeave) == null) {
            return;
        }
        RecyclerView recyclerView2 = recyclerView;
        String message = resource.getMessage();
        if (message == null) {
            message = "Failed to load student leave";
        }
        ToastExtKt.showErrorToast(recyclerView2, message);
    }

    @Override // in.etuwa.app.ui.leave.student.apply.ApplyStudentLeaveDialog.AddStudentLeaveCallBack
    public void onDismiss() {
        getStudentLeaveViewModel().getLeave();
    }

    @Override // in.etuwa.app.ui.base.BaseFragment
    protected void showBaseView() {
        RecyclerView recyclerView;
        StudentLeaveFragmentBinding studentLeaveFragmentBinding = get_binding();
        if (studentLeaveFragmentBinding == null || (recyclerView = studentLeaveFragmentBinding.rvStudentLeave) == null) {
            return;
        }
        RecycleExtKt.show(recyclerView);
    }

    @Override // in.etuwa.app.ui.base.BaseFragment
    protected void hideBaseView() {
        RecyclerView recyclerView;
        StudentLeaveFragmentBinding studentLeaveFragmentBinding = get_binding();
        if (studentLeaveFragmentBinding == null || (recyclerView = studentLeaveFragmentBinding.rvStudentLeave) == null) {
            return;
        }
        RecycleExtKt.hide(recyclerView);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this._binding = null;
    }
}