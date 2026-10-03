package in.etuwa.app.ui.dashboard.daywisetimetable;

import android.app.DatePickerDialog;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.DatePicker;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.firebase.crashlytics.buildtools.reloc.org.apache.commons.cli.HelpFormatter;
import com.itextpdf.svg.SvgConstants;
import in.etuwa.app.data.model.dash.daywisetimetaable.DayWiseResponse;
import in.etuwa.app.data.preference.SharedPrefManager;
import in.etuwa.app.databinding.FragmentDayWiseTimeTableBinding;
import in.etuwa.app.helper.MainCallBackListener;
import in.etuwa.app.ui.base.BaseFragment;
import in.etuwa.app.ui.dashboard.daywisetimetable.subjectplan.SubjectPlanDialog;
import in.etuwa.app.utils.RecycleExtKt;
import in.etuwa.app.utils.Resource;
import in.etuwa.app.utils.Status;
import in.etuwa.app.utils.ToastExtKt;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.androidx.viewmodel.ext.android.GetViewModelFactoryKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.scope.Scope;

/* JADX INFO: compiled from: DayWiseTimeTableFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
public final class DayWiseTimeTableFragment extends BaseFragment implements DayWiseTimeTableAdapter.CallBack, SubjectPlanDialog.StoreListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private FragmentDayWiseTimeTableBinding _binding;

    /* JADX INFO: renamed from: adapter$delegate, reason: from kotlin metadata */
    private final Lazy adapter;
    private String date;

    /* JADX INFO: renamed from: dayWiseTimeTableViewModel$delegate, reason: from kotlin metadata */
    private final Lazy dayWiseTimeTableViewModel;
    private MainCallBackListener listener;

    /* JADX INFO: renamed from: preference$delegate, reason: from kotlin metadata */
    private final Lazy preference;

    @JvmStatic
    public static final DayWiseTimeTableFragment newInstance() {
        return INSTANCE.newInstance();
    }

    @Override // in.etuwa.app.ui.dashboard.daywisetimetable.subjectplan.SubjectPlanDialog.StoreListener
    public void dismiss() {
    }

    @Override // in.etuwa.app.ui.base.BaseFragment
    protected void hideProgress() {
    }

    @Override // in.etuwa.app.ui.base.BaseFragment
    protected void showProgress() {
    }

    public DayWiseTimeTableFragment() {
        final DayWiseTimeTableFragment dayWiseTimeTableFragment = this;
        final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: in.etuwa.app.ui.dashboard.daywisetimetable.DayWiseTimeTableFragment$special$$inlined$viewModel$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return dayWiseTimeTableFragment;
            }
        };
        final Scope koinScope = AndroidKoinScopeExtKt.getKoinScope(dayWiseTimeTableFragment);
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.dayWiseTimeTableViewModel = FragmentViewModelLazyKt.createViewModelLazy(dayWiseTimeTableFragment, Reflection.getOrCreateKotlinClass(DayWiseTimeTableViewModel.class), new Function0<ViewModelStore>() { // from class: in.etuwa.app.ui.dashboard.daywisetimetable.DayWiseTimeTableFragment$special$$inlined$viewModel$default$3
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
        }, new Function0<ViewModelProvider.Factory>() { // from class: in.etuwa.app.ui.dashboard.daywisetimetable.DayWiseTimeTableFragment$special$$inlined$viewModel$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                return GetViewModelFactoryKt.getViewModelFactory((ViewModelStoreOwner) function0.invoke(), Reflection.getOrCreateKotlinClass(DayWiseTimeTableViewModel.class), qualifier, b, null, koinScope);
            }
        });
        final DayWiseTimeTableFragment dayWiseTimeTableFragment2 = this;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        final byte b2 = 0 == true ? 1 : 0;
        final byte b3 = 0 == true ? 1 : 0;
        this.adapter = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new Function0<DayWiseTimeTableAdapter>() { // from class: in.etuwa.app.ui.dashboard.daywisetimetable.DayWiseTimeTableFragment$special$$inlined$inject$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [in.etuwa.app.ui.dashboard.daywisetimetable.DayWiseTimeTableAdapter, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final DayWiseTimeTableAdapter invoke() {
                ComponentCallbacks componentCallbacks = dayWiseTimeTableFragment2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(DayWiseTimeTableAdapter.class), b2, b3);
            }
        });
        LazyThreadSafetyMode lazyThreadSafetyMode2 = LazyThreadSafetyMode.SYNCHRONIZED;
        final byte b4 = 0 == true ? 1 : 0;
        final byte b5 = 0 == true ? 1 : 0;
        this.preference = LazyKt.lazy(lazyThreadSafetyMode2, (Function0) new Function0<SharedPrefManager>() { // from class: in.etuwa.app.ui.dashboard.daywisetimetable.DayWiseTimeTableFragment$special$$inlined$inject$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [in.etuwa.app.data.preference.SharedPrefManager, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final SharedPrefManager invoke() {
                ComponentCallbacks componentCallbacks = dayWiseTimeTableFragment2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(SharedPrefManager.class), b4, b5);
            }
        });
        this.date = "";
    }

    private final DayWiseTimeTableViewModel getDayWiseTimeTableViewModel() {
        return (DayWiseTimeTableViewModel) this.dayWiseTimeTableViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final DayWiseTimeTableAdapter getAdapter() {
        return (DayWiseTimeTableAdapter) this.adapter.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: getBinding, reason: from getter */
    public final FragmentDayWiseTimeTableBinding get_binding() {
        return this._binding;
    }

    private final SharedPrefManager getPreference() {
        return (SharedPrefManager) this.preference.getValue();
    }

    public final String getDate() {
        return this.date;
    }

    public final void setDate(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.date = str;
    }

    /* JADX INFO: compiled from: DayWiseTimeTableFragment.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0007¨\u0006\u0005"}, d2 = {"Lin/etuwa/app/ui/dashboard/daywisetimetable/DayWiseTimeTableFragment$Companion;", "", "()V", "newInstance", "Lin/etuwa/app/ui/dashboard/daywisetimetable/DayWiseTimeTableFragment;", "app_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final DayWiseTimeTableFragment newInstance() {
            return new DayWiseTimeTableFragment();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this._binding = FragmentDayWiseTimeTableBinding.inflate(inflater, container, false);
        FragmentDayWiseTimeTableBinding fragmentDayWiseTimeTableBinding = get_binding();
        if (fragmentDayWiseTimeTableBinding != null) {
            fragmentDayWiseTimeTableBinding.setDayWiseTimeTableViewModel(getDayWiseTimeTableViewModel());
        }
        FragmentDayWiseTimeTableBinding fragmentDayWiseTimeTableBinding2 = get_binding();
        if (fragmentDayWiseTimeTableBinding2 != null) {
            fragmentDayWiseTimeTableBinding2.setLifecycleOwner(getViewLifecycleOwner());
        }
        FragmentDayWiseTimeTableBinding fragmentDayWiseTimeTableBinding3 = get_binding();
        if (fragmentDayWiseTimeTableBinding3 != null) {
            return fragmentDayWiseTimeTableBinding3.getRoot();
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
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.setTitle("Day Wise Timetable");
        }
        hideBaseView();
        FragmentDayWiseTimeTableBinding fragmentDayWiseTimeTableBinding = get_binding();
        RecyclerView recyclerView = fragmentDayWiseTimeTableBinding != null ? fragmentDayWiseTimeTableBinding.rvTimetable : null;
        if (recyclerView != null) {
            recyclerView.setAdapter(getAdapter());
        }
        getAdapter().setCallBack(this);
        getPreference().setNewLogin(false);
        listenResponse();
        Calendar calendar = Calendar.getInstance();
        final int i = calendar.get(1);
        final int i2 = calendar.get(2);
        final int i3 = calendar.get(5);
        Date date = new SimpleDateFormat("yyyy-M-d").parse(i + HelpFormatter.DEFAULT_OPT_PREFIX + (i2 + 1) + HelpFormatter.DEFAULT_OPT_PREFIX + i3);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
        Intrinsics.checkNotNull(date);
        String outputDateStr = simpleDateFormat.format(date);
        DayWiseTimeTableViewModel dayWiseTimeTableViewModel = getDayWiseTimeTableViewModel();
        Intrinsics.checkNotNullExpressionValue(outputDateStr, "outputDateStr");
        dayWiseTimeTableViewModel.getTableData(outputDateStr);
        this.date = outputDateStr;
        FragmentDayWiseTimeTableBinding fragmentDayWiseTimeTableBinding2 = get_binding();
        if (fragmentDayWiseTimeTableBinding2 != null && (floatingActionButton = fragmentDayWiseTimeTableBinding2.fabDatePicker) != null) {
            floatingActionButton.setOnClickListener(new View.OnClickListener() { // from class: in.etuwa.app.ui.dashboard.daywisetimetable.DayWiseTimeTableFragment$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    DayWiseTimeTableFragment.setUp$lambda$1(this.f$0, i, i2, i3, view);
                }
            });
        }
        FragmentDayWiseTimeTableBinding fragmentDayWiseTimeTableBinding3 = get_binding();
        if (fragmentDayWiseTimeTableBinding3 == null || (swipeRefreshLayout = fragmentDayWiseTimeTableBinding3.swipeLayout) == null) {
            return;
        }
        swipeRefreshLayout.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() { // from class: in.etuwa.app.ui.dashboard.daywisetimetable.DayWiseTimeTableFragment$$ExternalSyntheticLambda1
            @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.OnRefreshListener
            public final void onRefresh() {
                DayWiseTimeTableFragment.setUp$lambda$2(this.f$0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUp$lambda$1(final DayWiseTimeTableFragment this$0, int i, int i2, int i3, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        new DatePickerDialog(this$0.requireContext(), new DatePickerDialog.OnDateSetListener() { // from class: in.etuwa.app.ui.dashboard.daywisetimetable.DayWiseTimeTableFragment$$ExternalSyntheticLambda2
            @Override // android.app.DatePickerDialog.OnDateSetListener
            public final void onDateSet(DatePicker datePicker, int i4, int i5, int i6) {
                DayWiseTimeTableFragment.setUp$lambda$1$lambda$0(this.f$0, datePicker, i4, i5, i6);
            }
        }, i, i2, i3).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUp$lambda$1$lambda$0(DayWiseTimeTableFragment this$0, DatePicker datePicker, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Date date = new SimpleDateFormat("yyyy-M-d").parse(i + HelpFormatter.DEFAULT_OPT_PREFIX + (i2 + 1) + HelpFormatter.DEFAULT_OPT_PREFIX + i3);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
        Intrinsics.checkNotNull(date);
        String outputDateStr1 = simpleDateFormat.format(date);
        Intrinsics.checkNotNullExpressionValue(outputDateStr1, "outputDateStr1");
        this$0.date = outputDateStr1;
        this$0.getDayWiseTimeTableViewModel().getTableData(outputDateStr1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUp$lambda$2(DayWiseTimeTableFragment this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.getDayWiseTimeTableViewModel().getTableData(this$0.date);
        FragmentDayWiseTimeTableBinding fragmentDayWiseTimeTableBinding = this$0.get_binding();
        SwipeRefreshLayout swipeRefreshLayout = fragmentDayWiseTimeTableBinding != null ? fragmentDayWiseTimeTableBinding.swipeLayout : null;
        if (swipeRefreshLayout == null) {
            return;
        }
        swipeRefreshLayout.setRefreshing(false);
    }

    private final void listenResponse() {
        getDayWiseTimeTableViewModel().getTimeTableResponse().observe(getViewLifecycleOwner(), new DayWiseTimeTableFragment$sam$androidx_lifecycle_Observer$0(new Function1<Resource<? extends DayWiseResponse>, Unit>() { // from class: in.etuwa.app.ui.dashboard.daywisetimetable.DayWiseTimeTableFragment.listenResponse.1

            /* JADX INFO: renamed from: in.etuwa.app.ui.dashboard.daywisetimetable.DayWiseTimeTableFragment$listenResponse$1$WhenMappings */
            /* JADX INFO: compiled from: DayWiseTimeTableFragment.kt */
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

            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Resource<? extends DayWiseResponse> resource) {
                invoke2((Resource<DayWiseResponse>) resource);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Resource<DayWiseResponse> resource) {
                RecyclerView recyclerView;
                int i = WhenMappings.$EnumSwitchMapping$0[resource.getStatus().ordinal()];
                if (i == 1) {
                    DayWiseTimeTableFragment.this.hideProgress();
                    DayWiseResponse data = resource.getData();
                    if (data != null) {
                        DayWiseTimeTableFragment dayWiseTimeTableFragment = DayWiseTimeTableFragment.this;
                        dayWiseTimeTableFragment.showBaseView();
                        if (data.getTimetable().size() > 0) {
                            dayWiseTimeTableFragment.getAdapter().addItems(data.getTimetable().get(0).getSub());
                            return;
                        } else {
                            dayWiseTimeTableFragment.getAdapter().clearItems();
                            return;
                        }
                    }
                    return;
                }
                if (i == 2) {
                    DayWiseTimeTableFragment.this.showProgress();
                    return;
                }
                if (i == 3) {
                    DayWiseTimeTableFragment.this.hideProgress();
                    DayWiseTimeTableFragment.this.showBaseView();
                    return;
                }
                if (i != 4) {
                    return;
                }
                DayWiseTimeTableFragment.this.hideProgress();
                DayWiseTimeTableFragment.this.showBaseView();
                FragmentDayWiseTimeTableBinding fragmentDayWiseTimeTableBinding = DayWiseTimeTableFragment.this.get_binding();
                if (fragmentDayWiseTimeTableBinding == null || (recyclerView = fragmentDayWiseTimeTableBinding.rvTimetable) == null) {
                    return;
                }
                String message = resource.getMessage();
                Intrinsics.checkNotNull(message);
                ToastExtKt.showErrorToast(recyclerView, message);
            }
        }));
    }

    @Override // in.etuwa.app.ui.base.BaseFragment
    protected void showBaseView() {
        RecyclerView recyclerView;
        FragmentDayWiseTimeTableBinding fragmentDayWiseTimeTableBinding = get_binding();
        if (fragmentDayWiseTimeTableBinding == null || (recyclerView = fragmentDayWiseTimeTableBinding.rvTimetable) == null) {
            return;
        }
        RecycleExtKt.show(recyclerView);
    }

    @Override // in.etuwa.app.ui.base.BaseFragment
    protected void hideBaseView() {
        RecyclerView recyclerView;
        FragmentDayWiseTimeTableBinding fragmentDayWiseTimeTableBinding = get_binding();
        if (fragmentDayWiseTimeTableBinding == null || (recyclerView = fragmentDayWiseTimeTableBinding.rvTimetable) == null) {
            return;
        }
        RecycleExtKt.hide(recyclerView);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        if (context instanceof MainCallBackListener) {
            this.listener = (MainCallBackListener) context;
        } else {
            super.onAttach(context);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        getAdapter().setCallBack(null);
        this.listener = null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this._binding = null;
    }

    @Override // in.etuwa.app.ui.dashboard.daywisetimetable.DayWiseTimeTableAdapter.CallBack
    public void subjectPlanClicked(int postion, int hour) {
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "childFragmentManager");
        SubjectPlanDialog subjectPlanDialogNewInstance = SubjectPlanDialog.INSTANCE.newInstance(postion, this.date, hour);
        subjectPlanDialogNewInstance.setCallBack(this);
        subjectPlanDialogNewInstance.show(childFragmentManager, (String) null);
    }
}