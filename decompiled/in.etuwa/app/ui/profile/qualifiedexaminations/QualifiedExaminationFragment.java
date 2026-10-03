package in.etuwa.app.ui.profile.qualifiedexaminations;

import android.content.ComponentCallbacks;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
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
import com.google.firebase.analytics.FirebaseAnalytics;
import com.itextpdf.styledxmlparser.css.CommonCssConstants;
import com.itextpdf.svg.SvgConstants;
import in.etuwa.app.data.model.SuccessResponse;
import in.etuwa.app.data.model.profileasiet.qualifiedexamination.QualifiedExaminationResponse;
import in.etuwa.app.data.preference.SharedPrefManager;
import in.etuwa.app.databinding.FragmentQualifiedExaminationBinding;
import in.etuwa.app.ui.base.BaseFragment;
import in.etuwa.app.ui.profile.qualifiedexaminations.add.AddQualifiedExaminationDialog;
import in.etuwa.app.utils.RecycleExtKt;
import in.etuwa.app.utils.Resource;
import in.etuwa.app.utils.Status;
import in.etuwa.app.utils.ToastExtKt;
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

/* JADX INFO: compiled from: QualifiedExaminationFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class QualifiedExaminationFragment extends BaseFragment implements QualifiedExaminationAdapter.ExaminationListener, AddQualifiedExaminationDialog.AddQualifiedExaminationListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private FragmentQualifiedExaminationBinding _binding;

    /* JADX INFO: renamed from: adapter$delegate, reason: from kotlin metadata */
    private final Lazy adapter;

    /* JADX INFO: renamed from: preference$delegate, reason: from kotlin metadata */
    private final Lazy preference;

    /* JADX INFO: renamed from: qualifiedExaminationViewModel$delegate, reason: from kotlin metadata */
    private final Lazy qualifiedExaminationViewModel;

    /* JADX INFO: compiled from: QualifiedExaminationFragment.kt */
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final void deleteView$lambda$7(DialogInterface dialogInterface, int i) {
    }

    @JvmStatic
    public static final QualifiedExaminationFragment newInstance() {
        return INSTANCE.newInstance();
    }

    @Override // in.etuwa.app.ui.profile.qualifiedexaminations.QualifiedExaminationAdapter.ExaminationListener
    public boolean checkFileExistence(String fileName) {
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        return true;
    }

    @Override // in.etuwa.app.ui.base.BaseFragment
    protected void hideProgress() {
    }

    @Override // in.etuwa.app.ui.base.BaseFragment
    protected void showProgress() {
    }

    public QualifiedExaminationFragment() {
        final QualifiedExaminationFragment qualifiedExaminationFragment = this;
        final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: in.etuwa.app.ui.profile.qualifiedexaminations.QualifiedExaminationFragment$special$$inlined$viewModel$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return qualifiedExaminationFragment;
            }
        };
        final Scope koinScope = AndroidKoinScopeExtKt.getKoinScope(qualifiedExaminationFragment);
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.qualifiedExaminationViewModel = FragmentViewModelLazyKt.createViewModelLazy(qualifiedExaminationFragment, Reflection.getOrCreateKotlinClass(QualifiedExaminationViewModel.class), new Function0<ViewModelStore>() { // from class: in.etuwa.app.ui.profile.qualifiedexaminations.QualifiedExaminationFragment$special$$inlined$viewModel$default$3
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
        }, new Function0<ViewModelProvider.Factory>() { // from class: in.etuwa.app.ui.profile.qualifiedexaminations.QualifiedExaminationFragment$special$$inlined$viewModel$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                return GetViewModelFactoryKt.getViewModelFactory((ViewModelStoreOwner) function0.invoke(), Reflection.getOrCreateKotlinClass(QualifiedExaminationViewModel.class), qualifier, b, null, koinScope);
            }
        });
        final QualifiedExaminationFragment qualifiedExaminationFragment2 = this;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        final byte b2 = 0 == true ? 1 : 0;
        final byte b3 = 0 == true ? 1 : 0;
        this.adapter = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new Function0<QualifiedExaminationAdapter>() { // from class: in.etuwa.app.ui.profile.qualifiedexaminations.QualifiedExaminationFragment$special$$inlined$inject$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [in.etuwa.app.ui.profile.qualifiedexaminations.QualifiedExaminationAdapter, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final QualifiedExaminationAdapter invoke() {
                ComponentCallbacks componentCallbacks = qualifiedExaminationFragment2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(QualifiedExaminationAdapter.class), b2, b3);
            }
        });
        LazyThreadSafetyMode lazyThreadSafetyMode2 = LazyThreadSafetyMode.SYNCHRONIZED;
        final byte b4 = 0 == true ? 1 : 0;
        final byte b5 = 0 == true ? 1 : 0;
        this.preference = LazyKt.lazy(lazyThreadSafetyMode2, (Function0) new Function0<SharedPrefManager>() { // from class: in.etuwa.app.ui.profile.qualifiedexaminations.QualifiedExaminationFragment$special$$inlined$inject$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [in.etuwa.app.data.preference.SharedPrefManager, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final SharedPrefManager invoke() {
                ComponentCallbacks componentCallbacks = qualifiedExaminationFragment2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(SharedPrefManager.class), b4, b5);
            }
        });
    }

    private final QualifiedExaminationViewModel getQualifiedExaminationViewModel() {
        return (QualifiedExaminationViewModel) this.qualifiedExaminationViewModel.getValue();
    }

    private final QualifiedExaminationAdapter getAdapter() {
        return (QualifiedExaminationAdapter) this.adapter.getValue();
    }

    /* JADX INFO: renamed from: getBinding, reason: from getter */
    private final FragmentQualifiedExaminationBinding get_binding() {
        return this._binding;
    }

    private final SharedPrefManager getPreference() {
        return (SharedPrefManager) this.preference.getValue();
    }

    /* JADX INFO: compiled from: QualifiedExaminationFragment.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0007¨\u0006\u0005"}, d2 = {"Lin/etuwa/app/ui/profile/qualifiedexaminations/QualifiedExaminationFragment$Companion;", "", "()V", "newInstance", "Lin/etuwa/app/ui/profile/qualifiedexaminations/QualifiedExaminationFragment;", "app_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final QualifiedExaminationFragment newInstance() {
            return new QualifiedExaminationFragment();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this._binding = FragmentQualifiedExaminationBinding.inflate(inflater, container, false);
        FragmentQualifiedExaminationBinding fragmentQualifiedExaminationBinding = get_binding();
        if (fragmentQualifiedExaminationBinding != null) {
            fragmentQualifiedExaminationBinding.setQualifiedExaminationViewModel(getQualifiedExaminationViewModel());
        }
        FragmentQualifiedExaminationBinding fragmentQualifiedExaminationBinding2 = get_binding();
        if (fragmentQualifiedExaminationBinding2 != null) {
            fragmentQualifiedExaminationBinding2.setLifecycleOwner(getViewLifecycleOwner());
        }
        FragmentQualifiedExaminationBinding fragmentQualifiedExaminationBinding3 = get_binding();
        if (fragmentQualifiedExaminationBinding3 != null) {
            return fragmentQualifiedExaminationBinding3.getRoot();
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
        TextView textView;
        SwipeRefreshLayout swipeRefreshLayout;
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.setTitle("Qualified Examinations");
        }
        hideBaseView();
        FragmentQualifiedExaminationBinding fragmentQualifiedExaminationBinding = get_binding();
        RecyclerView recyclerView = fragmentQualifiedExaminationBinding != null ? fragmentQualifiedExaminationBinding.rvExam : null;
        if (recyclerView != null) {
            recyclerView.setAdapter(getAdapter());
        }
        getAdapter().setExaminationListener(this);
        getPreference().setNewLogin(false);
        listenResponse();
        listenDeleteResponse();
        getQualifiedExaminationViewModel().getQualifiedExaminationData();
        FragmentQualifiedExaminationBinding fragmentQualifiedExaminationBinding2 = get_binding();
        if (fragmentQualifiedExaminationBinding2 != null && (swipeRefreshLayout = fragmentQualifiedExaminationBinding2.swipeLayout) != null) {
            swipeRefreshLayout.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() { // from class: in.etuwa.app.ui.profile.qualifiedexaminations.QualifiedExaminationFragment$$ExternalSyntheticLambda0
                @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.OnRefreshListener
                public final void onRefresh() {
                    QualifiedExaminationFragment.setUp$lambda$0(this.f$0);
                }
            });
        }
        FragmentQualifiedExaminationBinding fragmentQualifiedExaminationBinding3 = get_binding();
        if (fragmentQualifiedExaminationBinding3 == null || (textView = fragmentQualifiedExaminationBinding3.addBtn) == null) {
            return;
        }
        textView.setOnClickListener(new View.OnClickListener() { // from class: in.etuwa.app.ui.profile.qualifiedexaminations.QualifiedExaminationFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                QualifiedExaminationFragment.setUp$lambda$1(this.f$0, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUp$lambda$0(QualifiedExaminationFragment this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.getQualifiedExaminationViewModel().getQualifiedExaminationData();
        FragmentQualifiedExaminationBinding fragmentQualifiedExaminationBinding = this$0.get_binding();
        SwipeRefreshLayout swipeRefreshLayout = fragmentQualifiedExaminationBinding != null ? fragmentQualifiedExaminationBinding.swipeLayout : null;
        if (swipeRefreshLayout == null) {
            return;
        }
        swipeRefreshLayout.setRefreshing(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUp$lambda$1(QualifiedExaminationFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        FragmentManager childFragmentManager = this$0.getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "childFragmentManager");
        AddQualifiedExaminationDialog addQualifiedExaminationDialogNewInstance = AddQualifiedExaminationDialog.INSTANCE.newInstance("", "", "");
        addQualifiedExaminationDialogNewInstance.setCallBack(this$0);
        addQualifiedExaminationDialogNewInstance.show(childFragmentManager, (String) null);
    }

    private final void listenResponse() {
        getQualifiedExaminationViewModel().getResponse().observe(getViewLifecycleOwner(), new Observer() { // from class: in.etuwa.app.ui.profile.qualifiedexaminations.QualifiedExaminationFragment$$ExternalSyntheticLambda2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                QualifiedExaminationFragment.listenResponse$lambda$3(this.f$0, (Resource) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void listenResponse$lambda$3(QualifiedExaminationFragment this$0, Resource resource) {
        RecyclerView recyclerView;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        int i = WhenMappings.$EnumSwitchMapping$0[resource.getStatus().ordinal()];
        if (i == 1) {
            this$0.hideProgress();
            QualifiedExaminationResponse qualifiedExaminationResponse = (QualifiedExaminationResponse) resource.getData();
            if (qualifiedExaminationResponse != null) {
                this$0.showBaseView();
                this$0.getAdapter().addItems(qualifiedExaminationResponse.getExamination());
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
        FragmentQualifiedExaminationBinding fragmentQualifiedExaminationBinding = this$0.get_binding();
        if (fragmentQualifiedExaminationBinding == null || (recyclerView = fragmentQualifiedExaminationBinding.rvExam) == null) {
            return;
        }
        String message = resource.getMessage();
        Intrinsics.checkNotNull(message);
        ToastExtKt.showErrorToast(recyclerView, message);
    }

    private final void listenDeleteResponse() {
        getQualifiedExaminationViewModel().getDeleteResponse().observe(getViewLifecycleOwner(), new Observer() { // from class: in.etuwa.app.ui.profile.qualifiedexaminations.QualifiedExaminationFragment$$ExternalSyntheticLambda3
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                QualifiedExaminationFragment.listenDeleteResponse$lambda$5(this.f$0, (Resource) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void listenDeleteResponse$lambda$5(QualifiedExaminationFragment this$0, Resource resource) {
        RecyclerView rvExam;
        RecyclerView rvExam2;
        RecyclerView recyclerView;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        int i = WhenMappings.$EnumSwitchMapping$0[resource.getStatus().ordinal()];
        if (i != 1) {
            if (i == 3) {
                this$0.hideProgress();
                return;
            }
            if (i != 4) {
                return;
            }
            this$0.hideProgress();
            FragmentQualifiedExaminationBinding fragmentQualifiedExaminationBinding = this$0.get_binding();
            if (fragmentQualifiedExaminationBinding == null || (recyclerView = fragmentQualifiedExaminationBinding.rvExam) == null) {
                return;
            }
            String message = resource.getMessage();
            Intrinsics.checkNotNull(message);
            ToastExtKt.showErrorToast(recyclerView, message);
            return;
        }
        this$0.hideProgress();
        SuccessResponse successResponse = (SuccessResponse) resource.getData();
        if (successResponse != null) {
            if (successResponse.getSuccess()) {
                FragmentQualifiedExaminationBinding fragmentQualifiedExaminationBinding2 = this$0.get_binding();
                if (fragmentQualifiedExaminationBinding2 != null && (rvExam2 = fragmentQualifiedExaminationBinding2.rvExam) != null) {
                    Intrinsics.checkNotNullExpressionValue(rvExam2, "rvExam");
                    ToastExtKt.showSuccessToast(rvExam2, successResponse.getMessage());
                }
                this$0.getQualifiedExaminationViewModel().getQualifiedExaminationData();
                return;
            }
            FragmentQualifiedExaminationBinding fragmentQualifiedExaminationBinding3 = this$0.get_binding();
            if (fragmentQualifiedExaminationBinding3 == null || (rvExam = fragmentQualifiedExaminationBinding3.rvExam) == null) {
                return;
            }
            Intrinsics.checkNotNullExpressionValue(rvExam, "rvExam");
            ToastExtKt.showErrorToast(rvExam, successResponse.getMessage());
        }
    }

    @Override // in.etuwa.app.ui.base.BaseFragment
    protected void showBaseView() {
        RecyclerView recyclerView;
        FragmentQualifiedExaminationBinding fragmentQualifiedExaminationBinding = get_binding();
        if (fragmentQualifiedExaminationBinding == null || (recyclerView = fragmentQualifiedExaminationBinding.rvExam) == null) {
            return;
        }
        RecycleExtKt.show(recyclerView);
    }

    @Override // in.etuwa.app.ui.base.BaseFragment
    protected void hideBaseView() {
        RecyclerView recyclerView;
        FragmentQualifiedExaminationBinding fragmentQualifiedExaminationBinding = get_binding();
        if (fragmentQualifiedExaminationBinding == null || (recyclerView = fragmentQualifiedExaminationBinding.rvExam) == null) {
            return;
        }
        RecycleExtKt.hide(recyclerView);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this._binding = null;
    }

    @Override // in.etuwa.app.ui.profile.qualifiedexaminations.QualifiedExaminationAdapter.ExaminationListener
    public void downloadFile(String url, String position) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(position, "position");
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(Uri.parse(url));
        startActivity(Intent.createChooser(intent, "Open With"));
    }

    @Override // in.etuwa.app.ui.profile.qualifiedexaminations.QualifiedExaminationAdapter.ExaminationListener
    public void editBtnClicked(String id, String name, String score) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(score, "score");
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "childFragmentManager");
        AddQualifiedExaminationDialog addQualifiedExaminationDialogNewInstance = AddQualifiedExaminationDialog.INSTANCE.newInstance(id, name, score);
        addQualifiedExaminationDialogNewInstance.setCallBack(this);
        addQualifiedExaminationDialogNewInstance.show(childFragmentManager, (String) null);
    }

    private final void deleteView(final String id) {
        AlertDialog.Builder builder = new AlertDialog.Builder(requireContext());
        builder.setMessage("Are you sure you want to Delete?");
        builder.setPositiveButton("Delete", new DialogInterface.OnClickListener() { // from class: in.etuwa.app.ui.profile.qualifiedexaminations.QualifiedExaminationFragment$$ExternalSyntheticLambda4
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                QualifiedExaminationFragment.deleteView$lambda$6(this.f$0, id, dialogInterface, i);
            }
        });
        builder.setNegativeButton("cancel", new DialogInterface.OnClickListener() { // from class: in.etuwa.app.ui.profile.qualifiedexaminations.QualifiedExaminationFragment$$ExternalSyntheticLambda5
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                QualifiedExaminationFragment.deleteView$lambda$7(dialogInterface, i);
            }
        });
        builder.setCancelable(false);
        builder.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void deleteView$lambda$6(QualifiedExaminationFragment this$0, String id, DialogInterface dialogInterface, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(id, "$id");
        this$0.getQualifiedExaminationViewModel().deleteQualifiedExaminationData(id);
    }

    @Override // in.etuwa.app.ui.profile.qualifiedexaminations.QualifiedExaminationAdapter.ExaminationListener
    public void deleteBtnClicked(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        deleteView(id);
    }

    @Override // in.etuwa.app.ui.profile.qualifiedexaminations.add.AddQualifiedExaminationDialog.AddQualifiedExaminationListener
    public void onDismiss() {
        getQualifiedExaminationViewModel().getQualifiedExaminationData();
    }
}