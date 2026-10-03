package in.etuwa.app.ui.result.session;

import android.content.ComponentCallbacks;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.TextView;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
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
import in.etuwa.app.R;
import in.etuwa.app.data.model.Semester;
import in.etuwa.app.data.model.result.ResultSeasonal;
import in.etuwa.app.data.preference.SharedPrefManager;
import in.etuwa.app.databinding.SessionalFragmentBinding;
import in.etuwa.app.helper.SemesterSpinnerAdapter;
import in.etuwa.app.ui.base.BaseFragment;
import in.etuwa.app.ui.leave.student.StudentLeaveAdapter;
import in.etuwa.app.ui.result.session.semlistdialogsession.SemListDialogTwo;
import in.etuwa.app.utils.RecycleExtKt;
import in.etuwa.app.utils.Resource;
import in.etuwa.app.utils.Status;
import in.etuwa.app.utils.ToastExtKt;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.androidx.viewmodel.ext.android.GetViewModelFactoryKt;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.parameter.ParametersHolderKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.scope.Scope;

/* JADX INFO: compiled from: SessionalFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class SessionalFragment extends BaseFragment implements SemListDialogTwo.SemDialogCallBack {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private SessionalFragmentBinding _binding;

    /* JADX INFO: renamed from: adapter$delegate, reason: from kotlin metadata */
    private final Lazy adapter;
    private boolean flag;

    /* JADX INFO: renamed from: preference$delegate, reason: from kotlin metadata */
    private final Lazy preference;
    private String semId;
    private final ArrayList<Semester> sessionList;

    /* JADX INFO: renamed from: sessionalViewModel$delegate, reason: from kotlin metadata */
    private final Lazy sessionalViewModel;

    /* JADX INFO: renamed from: spinnerAdapter$delegate, reason: from kotlin metadata */
    private final Lazy spinnerAdapter;

    /* JADX INFO: renamed from: spinnerAdapter2$delegate, reason: from kotlin metadata */
    private final Lazy spinnerAdapter2;

    /* JADX INFO: compiled from: SessionalFragment.kt */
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
    public static final SessionalFragment newInstance() {
        return INSTANCE.newInstance();
    }

    @Override // in.etuwa.app.ui.base.BaseFragment
    protected void hideProgress() {
    }

    @Override // in.etuwa.app.ui.base.BaseFragment
    protected void showProgress() {
    }

    public SessionalFragment() {
        final SessionalFragment sessionalFragment = this;
        final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: in.etuwa.app.ui.result.session.SessionalFragment$special$$inlined$viewModel$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return sessionalFragment;
            }
        };
        final Scope koinScope = AndroidKoinScopeExtKt.getKoinScope(sessionalFragment);
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.sessionalViewModel = FragmentViewModelLazyKt.createViewModelLazy(sessionalFragment, Reflection.getOrCreateKotlinClass(SessionalViewModel.class), new Function0<ViewModelStore>() { // from class: in.etuwa.app.ui.result.session.SessionalFragment$special$$inlined$viewModel$default$3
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
        }, new Function0<ViewModelProvider.Factory>() { // from class: in.etuwa.app.ui.result.session.SessionalFragment$special$$inlined$viewModel$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                return GetViewModelFactoryKt.getViewModelFactory((ViewModelStoreOwner) function0.invoke(), Reflection.getOrCreateKotlinClass(SessionalViewModel.class), qualifier, b, null, koinScope);
            }
        });
        final SessionalFragment sessionalFragment2 = this;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        final byte b2 = 0 == true ? 1 : 0;
        final byte b3 = 0 == true ? 1 : 0;
        this.adapter = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new Function0<SessionalAdapter>() { // from class: in.etuwa.app.ui.result.session.SessionalFragment$special$$inlined$inject$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [in.etuwa.app.ui.result.session.SessionalAdapter, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final SessionalAdapter invoke() {
                ComponentCallbacks componentCallbacks = sessionalFragment2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(SessionalAdapter.class), b2, b3);
            }
        });
        final Function0<ParametersHolder> function1 = new Function0<ParametersHolder>() { // from class: in.etuwa.app.ui.result.session.SessionalFragment$spinnerAdapter$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final ParametersHolder invoke() {
                return ParametersHolderKt.parametersOf(this.this$0.requireActivity());
            }
        };
        LazyThreadSafetyMode lazyThreadSafetyMode2 = LazyThreadSafetyMode.SYNCHRONIZED;
        final byte b4 = 0 == true ? 1 : 0;
        this.spinnerAdapter = LazyKt.lazy(lazyThreadSafetyMode2, (Function0) new Function0<SemesterSpinnerAdapter>() { // from class: in.etuwa.app.ui.result.session.SessionalFragment$special$$inlined$inject$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [in.etuwa.app.helper.SemesterSpinnerAdapter, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final SemesterSpinnerAdapter invoke() {
                ComponentCallbacks componentCallbacks = sessionalFragment2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(SemesterSpinnerAdapter.class), b4, function1);
            }
        });
        final Function0<ParametersHolder> function2 = new Function0<ParametersHolder>() { // from class: in.etuwa.app.ui.result.session.SessionalFragment$spinnerAdapter2$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final ParametersHolder invoke() {
                return ParametersHolderKt.parametersOf(this.this$0.requireActivity());
            }
        };
        LazyThreadSafetyMode lazyThreadSafetyMode3 = LazyThreadSafetyMode.SYNCHRONIZED;
        final byte b5 = 0 == true ? 1 : 0;
        this.spinnerAdapter2 = LazyKt.lazy(lazyThreadSafetyMode3, (Function0) new Function0<SemesterSpinnerAdapter>() { // from class: in.etuwa.app.ui.result.session.SessionalFragment$special$$inlined$inject$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [in.etuwa.app.helper.SemesterSpinnerAdapter, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final SemesterSpinnerAdapter invoke() {
                ComponentCallbacks componentCallbacks = sessionalFragment2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(SemesterSpinnerAdapter.class), b5, function2);
            }
        });
        LazyThreadSafetyMode lazyThreadSafetyMode4 = LazyThreadSafetyMode.SYNCHRONIZED;
        final byte b6 = 0 == true ? 1 : 0;
        final byte b7 = 0 == true ? 1 : 0;
        this.preference = LazyKt.lazy(lazyThreadSafetyMode4, (Function0) new Function0<SharedPrefManager>() { // from class: in.etuwa.app.ui.result.session.SessionalFragment$special$$inlined$inject$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [in.etuwa.app.data.preference.SharedPrefManager, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final SharedPrefManager invoke() {
                ComponentCallbacks componentCallbacks = sessionalFragment2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(SharedPrefManager.class), b6, b7);
            }
        });
        this.semId = getPreference().getUserSemId();
        this.sessionList = CollectionsKt.arrayListOf(new Semester(StudentLeaveAdapter.LEAVE_TYPE_ADVANCE, "Series Exam 1"), new Semester("2", "Series Exam 2"), new Semester(ExifInterface.GPS_MEASUREMENT_3D, "Series Exam 3"), new Semester("4", "Series Exam 4"), new Semester("5", "Series Exam 5"), new Semester("6", "Series Exam 6"), new Semester("7", "Series Exam 7"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SessionalViewModel getSessionalViewModel() {
        return (SessionalViewModel) this.sessionalViewModel.getValue();
    }

    private final SessionalAdapter getAdapter() {
        return (SessionalAdapter) this.adapter.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: getBinding, reason: from getter */
    public final SessionalFragmentBinding get_binding() {
        return this._binding;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SemesterSpinnerAdapter getSpinnerAdapter() {
        return (SemesterSpinnerAdapter) this.spinnerAdapter.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SemesterSpinnerAdapter getSpinnerAdapter2() {
        return (SemesterSpinnerAdapter) this.spinnerAdapter2.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SharedPrefManager getPreference() {
        return (SharedPrefManager) this.preference.getValue();
    }

    public final String getSemId() {
        return this.semId;
    }

    public final void setSemId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.semId = str;
    }

    /* JADX INFO: compiled from: SessionalFragment.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0007¨\u0006\u0005"}, d2 = {"Lin/etuwa/app/ui/result/session/SessionalFragment$Companion;", "", "()V", "newInstance", "Lin/etuwa/app/ui/result/session/SessionalFragment;", "app_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final SessionalFragment newInstance() {
            return new SessionalFragment();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this._binding = SessionalFragmentBinding.inflate(inflater, container, false);
        SessionalFragmentBinding sessionalFragmentBinding = get_binding();
        if (sessionalFragmentBinding != null) {
            sessionalFragmentBinding.setSessionalViewModel(getSessionalViewModel());
        }
        SessionalFragmentBinding sessionalFragmentBinding2 = get_binding();
        if (sessionalFragmentBinding2 != null) {
            sessionalFragmentBinding2.setLifecycleOwner(getViewLifecycleOwner());
        }
        SessionalFragmentBinding sessionalFragmentBinding3 = get_binding();
        if (sessionalFragmentBinding3 != null) {
            return sessionalFragmentBinding3.getRoot();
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
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.setTitle(getString(R.string.result));
        }
        SessionalFragmentBinding sessionalFragmentBinding = get_binding();
        RecyclerView recyclerView = sessionalFragmentBinding != null ? sessionalFragmentBinding.rvResultSession : null;
        if (recyclerView != null) {
            recyclerView.setAdapter(getAdapter());
        }
        SessionalFragmentBinding sessionalFragmentBinding2 = get_binding();
        Spinner spinner = sessionalFragmentBinding2 != null ? sessionalFragmentBinding2.spinnerSession : null;
        if (spinner != null) {
            spinner.setAdapter((SpinnerAdapter) getSpinnerAdapter());
        }
        SessionalFragmentBinding sessionalFragmentBinding3 = get_binding();
        Spinner spinner2 = sessionalFragmentBinding3 != null ? sessionalFragmentBinding3.spinnerSemester : null;
        if (spinner2 != null) {
            spinner2.setAdapter((SpinnerAdapter) getSpinnerAdapter2());
        }
        SessionalFragmentBinding sessionalFragmentBinding4 = get_binding();
        TextView textView = sessionalFragmentBinding4 != null ? sessionalFragmentBinding4.semesterText : null;
        if (textView != null) {
            textView.setText(getPreference().getUserSem());
        }
        getSpinnerAdapter().addItems(this.sessionList);
        SessionalFragmentBinding sessionalFragmentBinding5 = get_binding();
        if (sessionalFragmentBinding5 != null && (floatingActionButton = sessionalFragmentBinding5.fabSession) != null) {
            floatingActionButton.setOnClickListener(new View.OnClickListener() { // from class: in.etuwa.app.ui.result.session.SessionalFragment$$ExternalSyntheticLambda2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SessionalFragment.setUp$lambda$0(this.f$0, view);
                }
            });
        }
        listenResponse();
        listenSemResponse();
        SessionalFragmentBinding sessionalFragmentBinding6 = get_binding();
        Spinner spinner3 = sessionalFragmentBinding6 != null ? sessionalFragmentBinding6.spinnerSession : null;
        if (spinner3 != null) {
            spinner3.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() { // from class: in.etuwa.app.ui.result.session.SessionalFragment.setUp.2
                @Override // android.widget.AdapterView.OnItemSelectedListener
                public void onNothingSelected(AdapterView<?> parent) {
                }

                @Override // android.widget.AdapterView.OnItemSelectedListener
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                    SessionalFragment.this.getSessionalViewModel().getResult(SessionalFragment.this.getSemId(), SessionalFragment.this.getSpinnerAdapter().getSemester(position).getId());
                }
            });
        }
        SessionalFragmentBinding sessionalFragmentBinding7 = get_binding();
        Spinner spinner4 = sessionalFragmentBinding7 != null ? sessionalFragmentBinding7.spinnerSemester : null;
        if (spinner4 != null) {
            spinner4.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() { // from class: in.etuwa.app.ui.result.session.SessionalFragment.setUp.3
                @Override // android.widget.AdapterView.OnItemSelectedListener
                public void onNothingSelected(AdapterView<?> parent) {
                }

                @Override // android.widget.AdapterView.OnItemSelectedListener
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                    TextView textView2;
                    Spinner spinner5;
                    Spinner spinner6;
                    Semester semester = SessionalFragment.this.getSpinnerAdapter2().getSemester(position);
                    if (SessionalFragment.this.flag) {
                        SessionalFragment.this.getSessionalViewModel().getResult(semester.getId(), StudentLeaveAdapter.LEAVE_TYPE_ADVANCE);
                        SessionalFragmentBinding sessionalFragmentBinding8 = SessionalFragment.this.get_binding();
                        if (sessionalFragmentBinding8 != null && (spinner6 = sessionalFragmentBinding8.spinnerSession) != null) {
                            spinner6.setSelection(0);
                        }
                        SessionalFragmentBinding sessionalFragmentBinding9 = SessionalFragment.this.get_binding();
                        textView2 = sessionalFragmentBinding9 != null ? sessionalFragmentBinding9.semesterText : null;
                        if (textView2 != null) {
                            textView2.setText(semester.getName());
                        }
                        SessionalFragment.this.setSemId(semester.getId());
                        return;
                    }
                    SessionalFragment.this.flag = true;
                    int count = SessionalFragment.this.getSpinnerAdapter2().getCount();
                    for (int i = 0; i < count; i++) {
                        if (Intrinsics.areEqual(SessionalFragment.this.getPreference().getUserSemId(), SessionalFragment.this.getSpinnerAdapter2().getSemester(i).getId())) {
                            SessionalFragmentBinding sessionalFragmentBinding10 = SessionalFragment.this.get_binding();
                            if (sessionalFragmentBinding10 != null && (spinner5 = sessionalFragmentBinding10.spinnerSemester) != null) {
                                spinner5.setSelection(i);
                            }
                            SessionalFragmentBinding sessionalFragmentBinding11 = SessionalFragment.this.get_binding();
                            textView2 = sessionalFragmentBinding11 != null ? sessionalFragmentBinding11.semesterText : null;
                            if (textView2 != null) {
                                textView2.setText(SessionalFragment.this.getSpinnerAdapter2().getSemester(i).getName());
                            }
                            if (position == 0) {
                                SessionalFragment.this.getSessionalViewModel().getResult(SessionalFragment.this.getPreference().getUserSemId(), StudentLeaveAdapter.LEAVE_TYPE_ADVANCE);
                                return;
                            }
                            return;
                        }
                    }
                }
            });
        }
        getSessionalViewModel().getSemester();
        SessionalFragmentBinding sessionalFragmentBinding8 = get_binding();
        if (sessionalFragmentBinding8 == null || (swipeRefreshLayout = sessionalFragmentBinding8.swipeLayout) == null) {
            return;
        }
        swipeRefreshLayout.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() { // from class: in.etuwa.app.ui.result.session.SessionalFragment$$ExternalSyntheticLambda3
            @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.OnRefreshListener
            public final void onRefresh() {
                SessionalFragment.setUp$lambda$1(this.f$0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUp$lambda$0(SessionalFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        FragmentManager childFragmentManager = this$0.getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "childFragmentManager");
        SemListDialogTwo semListDialogTwoNewInstance = SemListDialogTwo.INSTANCE.newInstance();
        semListDialogTwoNewInstance.setCallBack(this$0);
        semListDialogTwoNewInstance.show(childFragmentManager, (String) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUp$lambda$1(SessionalFragment this$0) {
        Spinner spinner;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        SessionalFragmentBinding sessionalFragmentBinding = this$0.get_binding();
        if (sessionalFragmentBinding != null && (spinner = sessionalFragmentBinding.spinnerSession) != null) {
            spinner.setSelection(0);
        }
        this$0.getSessionalViewModel().getSemester();
        SessionalFragmentBinding sessionalFragmentBinding2 = this$0.get_binding();
        SwipeRefreshLayout swipeRefreshLayout = sessionalFragmentBinding2 != null ? sessionalFragmentBinding2.swipeLayout : null;
        if (swipeRefreshLayout == null) {
            return;
        }
        swipeRefreshLayout.setRefreshing(false);
    }

    private final void listenSemResponse() {
        getSessionalViewModel().getSemResponse().observe(getViewLifecycleOwner(), new Observer() { // from class: in.etuwa.app.ui.result.session.SessionalFragment$$ExternalSyntheticLambda1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SessionalFragment.listenSemResponse$lambda$3(this.f$0, (Resource) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void listenSemResponse$lambda$3(SessionalFragment this$0, Resource resource) {
        Spinner spinner;
        SwipeRefreshLayout swipeRefreshLayout;
        SwipeRefreshLayout swipeRefreshLayout2;
        RecyclerView recyclerView;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        int i = WhenMappings.$EnumSwitchMapping$0[resource.getStatus().ordinal()];
        boolValueOf = null;
        Boolean boolValueOf = null;
        if (i != 1) {
            if (i == 2) {
                SessionalFragmentBinding sessionalFragmentBinding = this$0.get_binding();
                if (sessionalFragmentBinding != null && (swipeRefreshLayout2 = sessionalFragmentBinding.swipeLayout) != null) {
                    boolValueOf = Boolean.valueOf(swipeRefreshLayout2.isRefreshing());
                }
                Intrinsics.checkNotNull(boolValueOf);
                if (boolValueOf.booleanValue()) {
                    return;
                }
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
            SessionalFragmentBinding sessionalFragmentBinding2 = this$0.get_binding();
            if (sessionalFragmentBinding2 == null || (recyclerView = sessionalFragmentBinding2.rvResultSession) == null) {
                return;
            }
            String message = resource.getMessage();
            Intrinsics.checkNotNull(message);
            ToastExtKt.showErrorToast(recyclerView, message);
            return;
        }
        this$0.hideProgress();
        this$0.showBaseView();
        ArrayList<Semester> arrayList = (ArrayList) resource.getData();
        if (arrayList != null) {
            this$0.getSpinnerAdapter2().addItems(arrayList);
            SessionalFragmentBinding sessionalFragmentBinding3 = this$0.get_binding();
            Boolean boolValueOf2 = (sessionalFragmentBinding3 == null || (swipeRefreshLayout = sessionalFragmentBinding3.swipeLayout) == null) ? null : Boolean.valueOf(swipeRefreshLayout.isRefreshing());
            Intrinsics.checkNotNull(boolValueOf2);
            if (boolValueOf2.booleanValue()) {
                SessionalFragmentBinding sessionalFragmentBinding4 = this$0.get_binding();
                SwipeRefreshLayout swipeRefreshLayout3 = sessionalFragmentBinding4 != null ? sessionalFragmentBinding4.swipeLayout : null;
                if (swipeRefreshLayout3 != null) {
                    swipeRefreshLayout3.setRefreshing(false);
                }
                int count = this$0.getSpinnerAdapter2().getCount();
                for (int i2 = 0; i2 < count; i2++) {
                    if (Intrinsics.areEqual(this$0.getPreference().getUserSemId(), this$0.getSpinnerAdapter2().getSemester(i2).getId())) {
                        SessionalFragmentBinding sessionalFragmentBinding5 = this$0.get_binding();
                        if (sessionalFragmentBinding5 != null && (spinner = sessionalFragmentBinding5.spinnerSemester) != null) {
                            spinner.setSelection(i2);
                        }
                        SessionalFragmentBinding sessionalFragmentBinding6 = this$0.get_binding();
                        TextView textView = sessionalFragmentBinding6 != null ? sessionalFragmentBinding6.semesterText : null;
                        if (textView == null) {
                            return;
                        }
                        textView.setText(this$0.getSpinnerAdapter2().getSemester(i2).getName());
                        return;
                    }
                }
            }
        }
    }

    private final void listenResponse() {
        getSessionalViewModel().getResponse().observe(getViewLifecycleOwner(), new Observer() { // from class: in.etuwa.app.ui.result.session.SessionalFragment$$ExternalSyntheticLambda0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SessionalFragment.listenResponse$lambda$5(this.f$0, (Resource) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void listenResponse$lambda$5(SessionalFragment this$0, Resource resource) {
        RecyclerView recyclerView;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        int i = WhenMappings.$EnumSwitchMapping$0[resource.getStatus().ordinal()];
        if (i == 1) {
            this$0.hideProgress();
            ArrayList<ResultSeasonal> arrayList = (ArrayList) resource.getData();
            if (arrayList != null) {
                this$0.showBaseView();
                this$0.getAdapter().addItems(arrayList);
                return;
            }
            return;
        }
        if (i == 2) {
            this$0.hideBaseView();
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
        SessionalFragmentBinding sessionalFragmentBinding = this$0.get_binding();
        if (sessionalFragmentBinding == null || (recyclerView = sessionalFragmentBinding.rvResultSession) == null) {
            return;
        }
        String message = resource.getMessage();
        Intrinsics.checkNotNull(message);
        ToastExtKt.showErrorToast(recyclerView, message);
    }

    @Override // in.etuwa.app.ui.base.BaseFragment
    protected void showBaseView() {
        RecyclerView recyclerView;
        SessionalFragmentBinding sessionalFragmentBinding = get_binding();
        if (sessionalFragmentBinding == null || (recyclerView = sessionalFragmentBinding.rvResultSession) == null) {
            return;
        }
        RecycleExtKt.show(recyclerView);
    }

    @Override // in.etuwa.app.ui.base.BaseFragment
    protected void hideBaseView() {
        RecyclerView recyclerView;
        SessionalFragmentBinding sessionalFragmentBinding = get_binding();
        if (sessionalFragmentBinding == null || (recyclerView = sessionalFragmentBinding.rvResultSession) == null) {
            return;
        }
        RecycleExtKt.hide(recyclerView);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this._binding = null;
    }

    @Override // in.etuwa.app.ui.result.session.semlistdialogsession.SemListDialogTwo.SemDialogCallBack
    public void loadSelectedSem(String id, String sem) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(sem, "sem");
        getSessionalViewModel().getResult(id, StudentLeaveAdapter.LEAVE_TYPE_ADVANCE);
        this.semId = id;
        SessionalFragmentBinding sessionalFragmentBinding = get_binding();
        TextView textView = sessionalFragmentBinding != null ? sessionalFragmentBinding.semesterText : null;
        if (textView == null) {
            return;
        }
        textView.setText(sem);
    }

    public final void onSemesterSelected(String id, String semName) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(semName, "semName");
        getSessionalViewModel().getResult(id, StudentLeaveAdapter.LEAVE_TYPE_ADVANCE);
        this.semId = id;
        SessionalFragmentBinding sessionalFragmentBinding = get_binding();
        TextView textView = sessionalFragmentBinding != null ? sessionalFragmentBinding.semesterText : null;
        if (textView == null) {
            return;
        }
        textView.setText(semName);
    }
}