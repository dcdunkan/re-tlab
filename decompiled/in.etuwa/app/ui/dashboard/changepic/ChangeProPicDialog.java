package in.etuwa.app.ui.dashboard.changepic;

import android.app.Dialog;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.firebase.messaging.Constants;
import com.itextpdf.svg.SvgConstants;
import de.hdodenhof.circleimageview.CircleImageView;
import in.etuwa.app.data.model.SuccessResponse;
import in.etuwa.app.data.model.dash.DashResponse;
import in.etuwa.app.databinding.ChangeProPicDialogBinding;
import in.etuwa.app.ui.base.BaseDialog;
import in.etuwa.app.ui.dashboard.DashboardFragment;
import in.etuwa.app.utils.ResolvUtilKt;
import in.etuwa.app.utils.Resource;
import in.etuwa.app.utils.Status;
import in.etuwa.app.utils.ToastExtKt;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.io.ByteStreamsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.androidx.viewmodel.ext.android.GetViewModelFactoryKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.scope.Scope;

/* JADX INFO: compiled from: ChangeProPicDialog.kt */
/* JADX INFO: loaded from: classes4.dex */
public final class ChangeProPicDialog extends BaseDialog {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private ChangeProPicDialogBinding _binding;
    private boolean canProUpload;
    private boolean canSignUpload;

    /* JADX INFO: renamed from: changeProPicDialogViewModel$delegate, reason: from kotlin metadata */
    private final Lazy changeProPicDialogViewModel;
    private ProfileCallBack listener;
    private File proFile;
    private File signFile;
    private int uploadCount;

    /* JADX INFO: compiled from: ChangeProPicDialog.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004"}, d2 = {"Lin/etuwa/app/ui/dashboard/changepic/ChangeProPicDialog$ProfileCallBack;", "", "onDismissProfile", "", "app_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public interface ProfileCallBack {
        void onDismissProfile();
    }

    /* JADX INFO: compiled from: ChangeProPicDialog.kt */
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
    public static final ChangeProPicDialog newInstance() {
        return INSTANCE.newInstance();
    }

    public ChangeProPicDialog() {
        final ChangeProPicDialog changeProPicDialog = this;
        final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: in.etuwa.app.ui.dashboard.changepic.ChangeProPicDialog$special$$inlined$viewModel$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return changeProPicDialog;
            }
        };
        final Scope koinScope = AndroidKoinScopeExtKt.getKoinScope(changeProPicDialog);
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.changeProPicDialogViewModel = FragmentViewModelLazyKt.createViewModelLazy(changeProPicDialog, Reflection.getOrCreateKotlinClass(ChangeProPicDialogViewModel.class), new Function0<ViewModelStore>() { // from class: in.etuwa.app.ui.dashboard.changepic.ChangeProPicDialog$special$$inlined$viewModel$default$3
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
        }, new Function0<ViewModelProvider.Factory>() { // from class: in.etuwa.app.ui.dashboard.changepic.ChangeProPicDialog$special$$inlined$viewModel$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                return GetViewModelFactoryKt.getViewModelFactory((ViewModelStoreOwner) function0.invoke(), Reflection.getOrCreateKotlinClass(ChangeProPicDialogViewModel.class), qualifier, b, null, koinScope);
            }
        });
        this.canProUpload = true;
        this.canSignUpload = true;
    }

    private final ChangeProPicDialogViewModel getChangeProPicDialogViewModel() {
        return (ChangeProPicDialogViewModel) this.changeProPicDialogViewModel.getValue();
    }

    /* JADX INFO: renamed from: getBinding, reason: from getter */
    private final ChangeProPicDialogBinding get_binding() {
        return this._binding;
    }

    /* JADX INFO: compiled from: ChangeProPicDialog.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0007¨\u0006\u0005"}, d2 = {"Lin/etuwa/app/ui/dashboard/changepic/ChangeProPicDialog$Companion;", "", "()V", "newInstance", "Lin/etuwa/app/ui/dashboard/changepic/ChangeProPicDialog;", "app_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final ChangeProPicDialog newInstance() {
            return new ChangeProPicDialog();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this._binding = ChangeProPicDialogBinding.inflate(inflater, container, false);
        ChangeProPicDialogBinding changeProPicDialogBinding = get_binding();
        if (changeProPicDialogBinding != null) {
            changeProPicDialogBinding.setChangeProPicDialogViewModel(getChangeProPicDialogViewModel());
        }
        ChangeProPicDialogBinding changeProPicDialogBinding2 = get_binding();
        if (changeProPicDialogBinding2 != null) {
            changeProPicDialogBinding2.setLifecycleOwner(this);
        }
        ChangeProPicDialogBinding changeProPicDialogBinding3 = get_binding();
        if (changeProPicDialogBinding3 != null) {
            return changeProPicDialogBinding3.getRoot();
        }
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        setUp();
    }

    @Override // in.etuwa.app.ui.base.BaseDialog
    protected void setUp() {
        TextView textView;
        ImageView imageView;
        CircleImageView circleImageView;
        Window window;
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.addFlags(128);
        }
        listenResponse();
        listenUploadResponse();
        listenProgressResponse();
        ChangeProPicDialogBinding changeProPicDialogBinding = get_binding();
        if (changeProPicDialogBinding != null && (circleImageView = changeProPicDialogBinding.ivProPic) != null) {
            circleImageView.setOnClickListener(new View.OnClickListener() { // from class: in.etuwa.app.ui.dashboard.changepic.ChangeProPicDialog$$ExternalSyntheticLambda2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ChangeProPicDialog.setUp$lambda$1(this.f$0, view);
                }
            });
        }
        ChangeProPicDialogBinding changeProPicDialogBinding2 = get_binding();
        if (changeProPicDialogBinding2 != null && (imageView = changeProPicDialogBinding2.ivSignature) != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: in.etuwa.app.ui.dashboard.changepic.ChangeProPicDialog$$ExternalSyntheticLambda3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ChangeProPicDialog.setUp$lambda$3(this.f$0, view);
                }
            });
        }
        ChangeProPicDialogBinding changeProPicDialogBinding3 = get_binding();
        if (changeProPicDialogBinding3 == null || (textView = changeProPicDialogBinding3.submitBtn) == null) {
            return;
        }
        textView.setOnClickListener(new View.OnClickListener() { // from class: in.etuwa.app.ui.dashboard.changepic.ChangeProPicDialog$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ChangeProPicDialog.setUp$lambda$4(this.f$0, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUp$lambda$1(ChangeProPicDialog this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intent intent = new Intent("android.intent.action.OPEN_DOCUMENT");
        intent.addCategory("android.intent.category.OPENABLE");
        intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", false);
        intent.setType("*/*");
        this$0.startActivityForResult(Intent.createChooser(intent, "Select a file"), 1000);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUp$lambda$3(ChangeProPicDialog this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intent intent = new Intent("android.intent.action.OPEN_DOCUMENT");
        intent.addCategory("android.intent.category.OPENABLE");
        intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", false);
        intent.setType("*/*");
        this$0.startActivityForResult(Intent.createChooser(intent, "Select a file"), 1001);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUp$lambda$4(ChangeProPicDialog this$0, View view) {
        ImageView imageView;
        CircleImageView circleImageView;
        CircleImageView circleImageView2;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        try {
            this$0.uploadCount = 0;
            File file = this$0.proFile;
            if (file != null) {
                this$0.uploadCount = 0 + 1;
                Intrinsics.checkNotNull(file);
                if (file.length() / ((long) 1024) > 100) {
                    this$0.canProUpload = false;
                    ChangeProPicDialogBinding changeProPicDialogBinding = this$0.get_binding();
                    if (changeProPicDialogBinding != null && (circleImageView2 = changeProPicDialogBinding.ivProPic) != null) {
                        ToastExtKt.showInfoToast(circleImageView2, "Profile File Size Limit Exceeds");
                    }
                }
            }
            File file2 = this$0.signFile;
            if (file2 != null) {
                this$0.uploadCount++;
                Intrinsics.checkNotNull(file2);
                if (file2.length() / ((long) 1024) > 30) {
                    this$0.canSignUpload = false;
                    ChangeProPicDialogBinding changeProPicDialogBinding2 = this$0.get_binding();
                    if (changeProPicDialogBinding2 != null && (circleImageView = changeProPicDialogBinding2.ivProPic) != null) {
                        ToastExtKt.showInfoToast(circleImageView, "Sign File Size Limit Exceeds");
                    }
                }
            }
            if (this$0.canProUpload || this$0.canSignUpload) {
                this$0.setCancelable(true);
                if (this$0.proFile != null) {
                    this$0.uploadCount--;
                    this$0.getChangeProPicDialogViewModel().uploadProPic(this$0.proFile);
                } else if (this$0.signFile != null) {
                    this$0.uploadCount--;
                    this$0.getChangeProPicDialogViewModel().uploadSignPic(this$0.signFile);
                }
                ChangeProPicDialogBinding changeProPicDialogBinding3 = this$0.get_binding();
                LinearLayout linearLayout = changeProPicDialogBinding3 != null ? changeProPicDialogBinding3.profileCard : null;
                if (linearLayout != null) {
                    linearLayout.setVisibility(8);
                }
                ChangeProPicDialogBinding changeProPicDialogBinding4 = this$0.get_binding();
                LinearLayout linearLayout2 = changeProPicDialogBinding4 != null ? changeProPicDialogBinding4.progressView : null;
                if (linearLayout2 == null) {
                    return;
                }
                linearLayout2.setVisibility(0);
            }
        } catch (Exception unused) {
            ChangeProPicDialogBinding changeProPicDialogBinding5 = this$0.get_binding();
            if (changeProPicDialogBinding5 == null || (imageView = changeProPicDialogBinding5.ivSignature) == null) {
                return;
            }
            ToastExtKt.showInfoToast(imageView, "Please Select A File");
        }
    }

    private final void listenResponse() {
        getChangeProPicDialogViewModel().getDashResponse().observe(getViewLifecycleOwner(), new Observer() { // from class: in.etuwa.app.ui.dashboard.changepic.ChangeProPicDialog$$ExternalSyntheticLambda5
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ChangeProPicDialog.listenResponse$lambda$6(this.f$0, (Resource) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void listenResponse$lambda$6(ChangeProPicDialog this$0, Resource resource) {
        ImageView imageView;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        int i = WhenMappings.$EnumSwitchMapping$0[resource.getStatus().ordinal()];
        if (i != 1) {
            if (i == 2) {
                this$0.showProgress();
                return;
            }
            if (i == 3) {
                this$0.hideProgress();
                return;
            }
            if (i != 4) {
                return;
            }
            this$0.hideProgress();
            ChangeProPicDialogBinding changeProPicDialogBinding = this$0.get_binding();
            if (changeProPicDialogBinding == null || (imageView = changeProPicDialogBinding.ivSignature) == null) {
                return;
            }
            String message = resource.getMessage();
            Intrinsics.checkNotNull(message);
            ToastExtKt.showErrorToast(imageView, message);
            return;
        }
        this$0.hideProgress();
        DashResponse dashResponse = (DashResponse) resource.getData();
        if (dashResponse != null) {
            try {
                RequestBuilder<Drawable> requestBuilderLoad = Glide.with(this$0.requireActivity()).load(dashResponse.getUrl());
                ChangeProPicDialogBinding changeProPicDialogBinding2 = this$0.get_binding();
                CircleImageView circleImageView = changeProPicDialogBinding2 != null ? changeProPicDialogBinding2.ivProPic : null;
                Intrinsics.checkNotNull(circleImageView);
                requestBuilderLoad.into(circleImageView);
                RequestBuilder<Drawable> requestBuilderLoad2 = Glide.with(this$0.requireActivity()).load(dashResponse.getUrlSign());
                ChangeProPicDialogBinding changeProPicDialogBinding3 = this$0.get_binding();
                ImageView imageView2 = changeProPicDialogBinding3 != null ? changeProPicDialogBinding3.ivSignature : null;
                Intrinsics.checkNotNull(imageView2);
                Intrinsics.checkNotNullExpressionValue(requestBuilderLoad2.into(imageView2), "{\n                      …                        }");
            } catch (Exception unused) {
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    private final void listenUploadResponse() {
        getChangeProPicDialogViewModel().getUploadResponse().observe(getViewLifecycleOwner(), new Observer() { // from class: in.etuwa.app.ui.dashboard.changepic.ChangeProPicDialog$$ExternalSyntheticLambda1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ChangeProPicDialog.listenUploadResponse$lambda$8(this.f$0, (Resource) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void listenUploadResponse$lambda$8(ChangeProPicDialog this$0, Resource resource) {
        LinearLayout linearLayout;
        ImageView ivSignature;
        ImageView ivSignature2;
        ImageView imageView;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        int i = WhenMappings.$EnumSwitchMapping$0[resource.getStatus().ordinal()];
        if (i != 1) {
            if (i == 3) {
                this$0.hideProgress();
                ChangeProPicDialogBinding changeProPicDialogBinding = this$0.get_binding();
                LinearLayout linearLayout2 = changeProPicDialogBinding != null ? changeProPicDialogBinding.progressView : null;
                if (linearLayout2 != null) {
                    linearLayout2.setVisibility(8);
                }
                ChangeProPicDialogBinding changeProPicDialogBinding2 = this$0.get_binding();
                linearLayout = changeProPicDialogBinding2 != null ? changeProPicDialogBinding2.profileCard : null;
                if (linearLayout == null) {
                    return;
                }
                linearLayout.setVisibility(0);
                return;
            }
            if (i != 4) {
                return;
            }
            this$0.hideProgress();
            ChangeProPicDialogBinding changeProPicDialogBinding3 = this$0.get_binding();
            if (changeProPicDialogBinding3 != null && (imageView = changeProPicDialogBinding3.ivSignature) != null) {
                String message = resource.getMessage();
                Intrinsics.checkNotNull(message);
                ToastExtKt.showErrorToast(imageView, message);
            }
            ChangeProPicDialogBinding changeProPicDialogBinding4 = this$0.get_binding();
            LinearLayout linearLayout3 = changeProPicDialogBinding4 != null ? changeProPicDialogBinding4.progressView : null;
            if (linearLayout3 != null) {
                linearLayout3.setVisibility(8);
            }
            ChangeProPicDialogBinding changeProPicDialogBinding5 = this$0.get_binding();
            linearLayout = changeProPicDialogBinding5 != null ? changeProPicDialogBinding5.profileCard : null;
            if (linearLayout == null) {
                return;
            }
            linearLayout.setVisibility(0);
            return;
        }
        this$0.hideProgress();
        SuccessResponse successResponse = (SuccessResponse) resource.getData();
        if (successResponse != null) {
            if (successResponse.getSuccess()) {
                ChangeProPicDialogBinding changeProPicDialogBinding6 = this$0.get_binding();
                LinearLayout linearLayout4 = changeProPicDialogBinding6 != null ? changeProPicDialogBinding6.progressView : null;
                if (linearLayout4 != null) {
                    linearLayout4.setVisibility(8);
                }
                ChangeProPicDialogBinding changeProPicDialogBinding7 = this$0.get_binding();
                linearLayout = changeProPicDialogBinding7 != null ? changeProPicDialogBinding7.profileCard : null;
                if (linearLayout != null) {
                    linearLayout.setVisibility(0);
                }
                int i2 = this$0.uploadCount;
                if (i2 != 0) {
                    this$0.uploadCount = i2 - 1;
                    this$0.getChangeProPicDialogViewModel().uploadSignPic(this$0.signFile);
                    return;
                }
                ChangeProPicDialogBinding changeProPicDialogBinding8 = this$0.get_binding();
                if (changeProPicDialogBinding8 != null && (ivSignature2 = changeProPicDialogBinding8.ivSignature) != null) {
                    Intrinsics.checkNotNullExpressionValue(ivSignature2, "ivSignature");
                    ToastExtKt.showSuccessToast(ivSignature2, successResponse.getMessage());
                }
                ProfileCallBack profileCallBack = this$0.listener;
                if (profileCallBack != null) {
                    profileCallBack.onDismissProfile();
                }
                this$0.dismiss();
                return;
            }
            ChangeProPicDialogBinding changeProPicDialogBinding9 = this$0.get_binding();
            LinearLayout linearLayout5 = changeProPicDialogBinding9 != null ? changeProPicDialogBinding9.progressView : null;
            if (linearLayout5 != null) {
                linearLayout5.setVisibility(8);
            }
            ChangeProPicDialogBinding changeProPicDialogBinding10 = this$0.get_binding();
            linearLayout = changeProPicDialogBinding10 != null ? changeProPicDialogBinding10.profileCard : null;
            if (linearLayout != null) {
                linearLayout.setVisibility(0);
            }
            ChangeProPicDialogBinding changeProPicDialogBinding11 = this$0.get_binding();
            if (changeProPicDialogBinding11 == null || (ivSignature = changeProPicDialogBinding11.ivSignature) == null) {
                return;
            }
            Intrinsics.checkNotNullExpressionValue(ivSignature, "ivSignature");
            ToastExtKt.showErrorToast(ivSignature, successResponse.getError());
        }
    }

    private final void listenProgressResponse() {
        getChangeProPicDialogViewModel().getProgressResponse().observe(getViewLifecycleOwner(), new Observer() { // from class: in.etuwa.app.ui.dashboard.changepic.ChangeProPicDialog$$ExternalSyntheticLambda0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ChangeProPicDialog.listenProgressResponse$lambda$10(this.f$0, (Resource) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void listenProgressResponse$lambda$10(ChangeProPicDialog this$0, Resource resource) {
        ImageView imageView;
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
            ChangeProPicDialogBinding changeProPicDialogBinding = this$0.get_binding();
            if (changeProPicDialogBinding == null || (imageView = changeProPicDialogBinding.ivSignature) == null) {
                return;
            }
            String message = resource.getMessage();
            Intrinsics.checkNotNull(message);
            ToastExtKt.showErrorToast(imageView, message);
            return;
        }
        this$0.hideProgress();
        Float f = (Float) resource.getData();
        if (f != null) {
            float fFloatValue = f.floatValue();
            ChangeProPicDialogBinding changeProPicDialogBinding2 = this$0.get_binding();
            ProgressBar progressBar = changeProPicDialogBinding2 != null ? changeProPicDialogBinding2.uploadProgressbar : null;
            if (progressBar != null) {
                progressBar.setProgress((int) fFloatValue);
            }
            ChangeProPicDialogBinding changeProPicDialogBinding3 = this$0.get_binding();
            TextView textView = changeProPicDialogBinding3 != null ? changeProPicDialogBinding3.progressText : null;
            if (textView != null) {
                textView.setText(((int) fFloatValue) + " %");
            }
            if (((int) fFloatValue) == 100) {
                this$0.showProgress();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x006f A[Catch: Exception -> 0x01b4, TryCatch #0 {Exception -> 0x01b4, blocks: (B:5:0x000c, B:9:0x0032, B:11:0x0038, B:13:0x003e, B:16:0x0046, B:21:0x0052, B:30:0x0069, B:32:0x006f, B:34:0x0075, B:37:0x007c, B:39:0x0087, B:41:0x008d, B:43:0x0093, B:45:0x0099, B:47:0x00a2, B:49:0x00d4, B:50:0x00d6, B:24:0x005a, B:27:0x0061, B:52:0x00e1, B:54:0x00e7, B:56:0x00eb, B:57:0x00f5, B:59:0x00fb, B:61:0x0101, B:64:0x0109, B:69:0x0115, B:78:0x012c, B:80:0x0132, B:82:0x0138, B:85:0x013f, B:87:0x014a, B:89:0x0150, B:91:0x0156, B:93:0x015c, B:95:0x0165, B:97:0x0197, B:98:0x0199, B:72:0x011d, B:75:0x0124, B:100:0x01a1, B:102:0x01a7, B:104:0x01ab), top: B:109:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:39:0x0087 A[Catch: Exception -> 0x01b4, TryCatch #0 {Exception -> 0x01b4, blocks: (B:5:0x000c, B:9:0x0032, B:11:0x0038, B:13:0x003e, B:16:0x0046, B:21:0x0052, B:30:0x0069, B:32:0x006f, B:34:0x0075, B:37:0x007c, B:39:0x0087, B:41:0x008d, B:43:0x0093, B:45:0x0099, B:47:0x00a2, B:49:0x00d4, B:50:0x00d6, B:24:0x005a, B:27:0x0061, B:52:0x00e1, B:54:0x00e7, B:56:0x00eb, B:57:0x00f5, B:59:0x00fb, B:61:0x0101, B:64:0x0109, B:69:0x0115, B:78:0x012c, B:80:0x0132, B:82:0x0138, B:85:0x013f, B:87:0x014a, B:89:0x0150, B:91:0x0156, B:93:0x015c, B:95:0x0165, B:97:0x0197, B:98:0x0199, B:72:0x011d, B:75:0x0124, B:100:0x01a1, B:102:0x01a7, B:104:0x01ab), top: B:109:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:40:0x008c  */
    /* JADX WARN: Code duplicated, block: B:43:0x0093 A[Catch: Exception -> 0x01b4, TryCatch #0 {Exception -> 0x01b4, blocks: (B:5:0x000c, B:9:0x0032, B:11:0x0038, B:13:0x003e, B:16:0x0046, B:21:0x0052, B:30:0x0069, B:32:0x006f, B:34:0x0075, B:37:0x007c, B:39:0x0087, B:41:0x008d, B:43:0x0093, B:45:0x0099, B:47:0x00a2, B:49:0x00d4, B:50:0x00d6, B:24:0x005a, B:27:0x0061, B:52:0x00e1, B:54:0x00e7, B:56:0x00eb, B:57:0x00f5, B:59:0x00fb, B:61:0x0101, B:64:0x0109, B:69:0x0115, B:78:0x012c, B:80:0x0132, B:82:0x0138, B:85:0x013f, B:87:0x014a, B:89:0x0150, B:91:0x0156, B:93:0x015c, B:95:0x0165, B:97:0x0197, B:98:0x0199, B:72:0x011d, B:75:0x0124, B:100:0x01a1, B:102:0x01a7, B:104:0x01ab), top: B:109:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:49:0x00d4 A[Catch: Exception -> 0x01b4, TryCatch #0 {Exception -> 0x01b4, blocks: (B:5:0x000c, B:9:0x0032, B:11:0x0038, B:13:0x003e, B:16:0x0046, B:21:0x0052, B:30:0x0069, B:32:0x006f, B:34:0x0075, B:37:0x007c, B:39:0x0087, B:41:0x008d, B:43:0x0093, B:45:0x0099, B:47:0x00a2, B:49:0x00d4, B:50:0x00d6, B:24:0x005a, B:27:0x0061, B:52:0x00e1, B:54:0x00e7, B:56:0x00eb, B:57:0x00f5, B:59:0x00fb, B:61:0x0101, B:64:0x0109, B:69:0x0115, B:78:0x012c, B:80:0x0132, B:82:0x0138, B:85:0x013f, B:87:0x014a, B:89:0x0150, B:91:0x0156, B:93:0x015c, B:95:0x0165, B:97:0x0197, B:98:0x0199, B:72:0x011d, B:75:0x0124, B:100:0x01a1, B:102:0x01a7, B:104:0x01ab), top: B:109:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:51:0x00e0 A[ADDED_TO_REGION, ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:80:0x0132 A[Catch: Exception -> 0x01b4, TryCatch #0 {Exception -> 0x01b4, blocks: (B:5:0x000c, B:9:0x0032, B:11:0x0038, B:13:0x003e, B:16:0x0046, B:21:0x0052, B:30:0x0069, B:32:0x006f, B:34:0x0075, B:37:0x007c, B:39:0x0087, B:41:0x008d, B:43:0x0093, B:45:0x0099, B:47:0x00a2, B:49:0x00d4, B:50:0x00d6, B:24:0x005a, B:27:0x0061, B:52:0x00e1, B:54:0x00e7, B:56:0x00eb, B:57:0x00f5, B:59:0x00fb, B:61:0x0101, B:64:0x0109, B:69:0x0115, B:78:0x012c, B:80:0x0132, B:82:0x0138, B:85:0x013f, B:87:0x014a, B:89:0x0150, B:91:0x0156, B:93:0x015c, B:95:0x0165, B:97:0x0197, B:98:0x0199, B:72:0x011d, B:75:0x0124, B:100:0x01a1, B:102:0x01a7, B:104:0x01ab), top: B:109:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:87:0x014a A[Catch: Exception -> 0x01b4, TryCatch #0 {Exception -> 0x01b4, blocks: (B:5:0x000c, B:9:0x0032, B:11:0x0038, B:13:0x003e, B:16:0x0046, B:21:0x0052, B:30:0x0069, B:32:0x006f, B:34:0x0075, B:37:0x007c, B:39:0x0087, B:41:0x008d, B:43:0x0093, B:45:0x0099, B:47:0x00a2, B:49:0x00d4, B:50:0x00d6, B:24:0x005a, B:27:0x0061, B:52:0x00e1, B:54:0x00e7, B:56:0x00eb, B:57:0x00f5, B:59:0x00fb, B:61:0x0101, B:64:0x0109, B:69:0x0115, B:78:0x012c, B:80:0x0132, B:82:0x0138, B:85:0x013f, B:87:0x014a, B:89:0x0150, B:91:0x0156, B:93:0x015c, B:95:0x0165, B:97:0x0197, B:98:0x0199, B:72:0x011d, B:75:0x0124, B:100:0x01a1, B:102:0x01a7, B:104:0x01ab), top: B:109:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:88:0x014f  */
    /* JADX WARN: Code duplicated, block: B:91:0x0156 A[Catch: Exception -> 0x01b4, TryCatch #0 {Exception -> 0x01b4, blocks: (B:5:0x000c, B:9:0x0032, B:11:0x0038, B:13:0x003e, B:16:0x0046, B:21:0x0052, B:30:0x0069, B:32:0x006f, B:34:0x0075, B:37:0x007c, B:39:0x0087, B:41:0x008d, B:43:0x0093, B:45:0x0099, B:47:0x00a2, B:49:0x00d4, B:50:0x00d6, B:24:0x005a, B:27:0x0061, B:52:0x00e1, B:54:0x00e7, B:56:0x00eb, B:57:0x00f5, B:59:0x00fb, B:61:0x0101, B:64:0x0109, B:69:0x0115, B:78:0x012c, B:80:0x0132, B:82:0x0138, B:85:0x013f, B:87:0x014a, B:89:0x0150, B:91:0x0156, B:93:0x015c, B:95:0x0165, B:97:0x0197, B:98:0x0199, B:72:0x011d, B:75:0x0124, B:100:0x01a1, B:102:0x01a7, B:104:0x01ab), top: B:109:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:94:0x0164  */
    /* JADX WARN: Code duplicated, block: B:97:0x0197 A[Catch: Exception -> 0x01b4, TryCatch #0 {Exception -> 0x01b4, blocks: (B:5:0x000c, B:9:0x0032, B:11:0x0038, B:13:0x003e, B:16:0x0046, B:21:0x0052, B:30:0x0069, B:32:0x006f, B:34:0x0075, B:37:0x007c, B:39:0x0087, B:41:0x008d, B:43:0x0093, B:45:0x0099, B:47:0x00a2, B:49:0x00d4, B:50:0x00d6, B:24:0x005a, B:27:0x0061, B:52:0x00e1, B:54:0x00e7, B:56:0x00eb, B:57:0x00f5, B:59:0x00fb, B:61:0x0101, B:64:0x0109, B:69:0x0115, B:78:0x012c, B:80:0x0132, B:82:0x0138, B:85:0x013f, B:87:0x014a, B:89:0x0150, B:91:0x0156, B:93:0x015c, B:95:0x0165, B:97:0x0197, B:98:0x0199, B:72:0x011d, B:75:0x0124, B:100:0x01a1, B:102:0x01a7, B:104:0x01ab), top: B:109:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:99:0x01a0 A[ADDED_TO_REGION, ORIG_RETURN, RETURN] */
    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        TextView submitBtn;
        Context context;
        ContentResolver contentResolver;
        ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor;
        Context context2;
        File cacheDir;
        Context context3;
        String fileName;
        ImageView imageView;
        ContentResolver contentResolver2;
        ContentResolver contentResolver3;
        TextView submitBtn2;
        Context context4;
        ContentResolver contentResolver4;
        ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor2;
        Context context5;
        File cacheDir2;
        Context context6;
        String fileName2;
        ContentResolver contentResolver5;
        ContentResolver contentResolver6;
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode != -1 || data == null) {
            return;
        }
        try {
            Uri data2 = data.getData();
            if (data2 != null) {
                if (requestCode == 1000) {
                    Context context7 = getContext();
                    String type = (context7 == null || (contentResolver6 = context7.getContentResolver()) == null) ? null : contentResolver6.getType(data2);
                    if (type != null) {
                        int iHashCode = type.hashCode();
                        if (iHashCode == -1487394660) {
                            if (!type.equals("image/jpeg")) {
                            }
                            context4 = getContext();
                            if (context4 == null) {
                                return;
                            }
                            Intrinsics.checkNotNullExpressionValue(parcelFileDescriptorOpenFileDescriptor2, "context?.contentResolver…              ) ?: return");
                            context5 = getContext();
                            if (context5 != null) {
                                cacheDir2 = context5.getCacheDir();
                            } else {
                                cacheDir2 = null;
                            }
                            context6 = getContext();
                            if (context6 != null) {
                                fileName2 = null;
                            } else {
                                fileName2 = null;
                            }
                            this.proFile = new File(cacheDir2, fileName2);
                            ByteStreamsKt.copyTo$default(new FileInputStream(parcelFileDescriptorOpenFileDescriptor2.getFileDescriptor()), new FileOutputStream(this.proFile), 0, 2, null);
                            RequestBuilder<Drawable> requestBuilderLoad = Glide.with(requireActivity()).load(this.proFile);
                            ChangeProPicDialogBinding changeProPicDialogBinding = get_binding();
                            if (changeProPicDialogBinding != null) {
                            }
                            Intrinsics.checkNotNull(imageView);
                            requestBuilderLoad.into(imageView);
                            return;
                        }
                        if (iHashCode != -879264467) {
                            if (iHashCode != -879258763 || !type.equals("image/png")) {
                            }
                            context4 = getContext();
                            if (context4 == null && (contentResolver4 = context4.getContentResolver()) != null && (parcelFileDescriptorOpenFileDescriptor2 = contentResolver4.openFileDescriptor(data2, "r", null)) != null) {
                                Intrinsics.checkNotNullExpressionValue(parcelFileDescriptorOpenFileDescriptor2, "context?.contentResolver…              ) ?: return");
                                context5 = getContext();
                                if (context5 != null) {
                                    cacheDir2 = context5.getCacheDir();
                                } else {
                                    cacheDir2 = null;
                                }
                                context6 = getContext();
                                if (context6 != null || (contentResolver5 = context6.getContentResolver()) == null) {
                                    fileName2 = null;
                                } else {
                                    Intrinsics.checkNotNullExpressionValue(contentResolver5, "contentResolver");
                                    fileName2 = ResolvUtilKt.getFileName(contentResolver5, data2);
                                }
                                this.proFile = new File(cacheDir2, fileName2);
                                ByteStreamsKt.copyTo$default(new FileInputStream(parcelFileDescriptorOpenFileDescriptor2.getFileDescriptor()), new FileOutputStream(this.proFile), 0, 2, null);
                                RequestBuilder<Drawable> requestBuilderLoad2 = Glide.with(requireActivity()).load(this.proFile);
                                ChangeProPicDialogBinding changeProPicDialogBinding2 = get_binding();
                                imageView = changeProPicDialogBinding2 != null ? changeProPicDialogBinding2.ivProPic : null;
                                Intrinsics.checkNotNull(imageView);
                                requestBuilderLoad2.into(imageView);
                                return;
                            }
                            return;
                        }
                        if (type.equals("image/jpg")) {
                            context4 = getContext();
                            if (context4 == null) {
                                return;
                            }
                            Intrinsics.checkNotNullExpressionValue(parcelFileDescriptorOpenFileDescriptor2, "context?.contentResolver…              ) ?: return");
                            context5 = getContext();
                            if (context5 != null) {
                                cacheDir2 = context5.getCacheDir();
                            } else {
                                cacheDir2 = null;
                            }
                            context6 = getContext();
                            if (context6 != null) {
                                fileName2 = null;
                            } else {
                                fileName2 = null;
                            }
                            this.proFile = new File(cacheDir2, fileName2);
                            ByteStreamsKt.copyTo$default(new FileInputStream(parcelFileDescriptorOpenFileDescriptor2.getFileDescriptor()), new FileOutputStream(this.proFile), 0, 2, null);
                            RequestBuilder<Drawable> requestBuilderLoad3 = Glide.with(requireActivity()).load(this.proFile);
                            ChangeProPicDialogBinding changeProPicDialogBinding3 = get_binding();
                            if (changeProPicDialogBinding3 != null) {
                            }
                            Intrinsics.checkNotNull(imageView);
                            requestBuilderLoad3.into(imageView);
                            return;
                        }
                    }
                    ChangeProPicDialogBinding changeProPicDialogBinding4 = get_binding();
                    if (changeProPicDialogBinding4 == null || (submitBtn2 = changeProPicDialogBinding4.submitBtn) == null) {
                        return;
                    }
                    Intrinsics.checkNotNullExpressionValue(submitBtn2, "submitBtn");
                    ToastExtKt.showInfoToast(submitBtn2, "Please select a JPG, JPEG, or PNG file");
                    return;
                }
                Context context8 = getContext();
                String type2 = (context8 == null || (contentResolver3 = context8.getContentResolver()) == null) ? null : contentResolver3.getType(data2);
                if (type2 != null) {
                    int iHashCode2 = type2.hashCode();
                    if (iHashCode2 == -1487394660) {
                        if (!type2.equals("image/jpeg")) {
                        }
                        context = getContext();
                        if (context == null) {
                            return;
                        }
                        Intrinsics.checkNotNullExpressionValue(parcelFileDescriptorOpenFileDescriptor, "context?.contentResolver…              ) ?: return");
                        context2 = getContext();
                        if (context2 != null) {
                            cacheDir = context2.getCacheDir();
                        } else {
                            cacheDir = null;
                        }
                        context3 = getContext();
                        if (context3 != null) {
                            fileName = null;
                        } else {
                            fileName = null;
                        }
                        this.signFile = new File(cacheDir, fileName);
                        ByteStreamsKt.copyTo$default(new FileInputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor()), new FileOutputStream(this.signFile), 0, 2, null);
                        RequestBuilder<Drawable> requestBuilderLoad4 = Glide.with(requireActivity()).load(this.signFile);
                        ChangeProPicDialogBinding changeProPicDialogBinding5 = get_binding();
                        if (changeProPicDialogBinding5 != null) {
                        }
                        Intrinsics.checkNotNull(imageView);
                        requestBuilderLoad4.into(imageView);
                        return;
                    }
                    if (iHashCode2 != -879264467) {
                        if (iHashCode2 != -879258763 || !type2.equals("image/png")) {
                        }
                        context = getContext();
                        if (context == null && (contentResolver = context.getContentResolver()) != null && (parcelFileDescriptorOpenFileDescriptor = contentResolver.openFileDescriptor(data2, "r", null)) != null) {
                            Intrinsics.checkNotNullExpressionValue(parcelFileDescriptorOpenFileDescriptor, "context?.contentResolver…              ) ?: return");
                            context2 = getContext();
                            if (context2 != null) {
                                cacheDir = context2.getCacheDir();
                            } else {
                                cacheDir = null;
                            }
                            context3 = getContext();
                            if (context3 != null || (contentResolver2 = context3.getContentResolver()) == null) {
                                fileName = null;
                            } else {
                                Intrinsics.checkNotNullExpressionValue(contentResolver2, "contentResolver");
                                fileName = ResolvUtilKt.getFileName(contentResolver2, data2);
                            }
                            this.signFile = new File(cacheDir, fileName);
                            ByteStreamsKt.copyTo$default(new FileInputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor()), new FileOutputStream(this.signFile), 0, 2, null);
                            RequestBuilder<Drawable> requestBuilderLoad5 = Glide.with(requireActivity()).load(this.signFile);
                            ChangeProPicDialogBinding changeProPicDialogBinding6 = get_binding();
                            imageView = changeProPicDialogBinding6 != null ? changeProPicDialogBinding6.ivSignature : null;
                            Intrinsics.checkNotNull(imageView);
                            requestBuilderLoad5.into(imageView);
                            return;
                        }
                        return;
                    }
                    if (type2.equals("image/jpg")) {
                        context = getContext();
                        if (context == null) {
                            return;
                        }
                        Intrinsics.checkNotNullExpressionValue(parcelFileDescriptorOpenFileDescriptor, "context?.contentResolver…              ) ?: return");
                        context2 = getContext();
                        if (context2 != null) {
                            cacheDir = context2.getCacheDir();
                        } else {
                            cacheDir = null;
                        }
                        context3 = getContext();
                        if (context3 != null) {
                            fileName = null;
                        } else {
                            fileName = null;
                        }
                        this.signFile = new File(cacheDir, fileName);
                        ByteStreamsKt.copyTo$default(new FileInputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor()), new FileOutputStream(this.signFile), 0, 2, null);
                        RequestBuilder<Drawable> requestBuilderLoad6 = Glide.with(requireActivity()).load(this.signFile);
                        ChangeProPicDialogBinding changeProPicDialogBinding7 = get_binding();
                        if (changeProPicDialogBinding7 != null) {
                        }
                        Intrinsics.checkNotNull(imageView);
                        requestBuilderLoad6.into(imageView);
                        return;
                    }
                }
                ChangeProPicDialogBinding changeProPicDialogBinding8 = get_binding();
                if (changeProPicDialogBinding8 == null || (submitBtn = changeProPicDialogBinding8.submitBtn) == null) {
                    return;
                }
                Intrinsics.checkNotNullExpressionValue(submitBtn, "submitBtn");
                ToastExtKt.showInfoToast(submitBtn, "Please select a JPG, JPEG, or PNG file");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void setProfileCallBack(DashboardFragment context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.listener = context;
    }

    @Override // in.etuwa.app.ui.base.BaseDialog
    protected void showProgress() {
        ChangeProPicDialogBinding changeProPicDialogBinding = get_binding();
        ProgressBar progressBar = changeProPicDialogBinding != null ? changeProPicDialogBinding.loader : null;
        if (progressBar == null) {
            return;
        }
        progressBar.setVisibility(0);
    }

    @Override // in.etuwa.app.ui.base.BaseDialog
    protected void hideProgress() {
        ChangeProPicDialogBinding changeProPicDialogBinding = get_binding();
        ProgressBar progressBar = changeProPicDialogBinding != null ? changeProPicDialogBinding.loader : null;
        if (progressBar == null) {
            return;
        }
        progressBar.setVisibility(8);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this._binding = null;
    }
}