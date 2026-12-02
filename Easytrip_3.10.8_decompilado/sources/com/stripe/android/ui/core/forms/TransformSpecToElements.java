package com.stripe.android.ui.core.forms;

import com.stripe.android.paymentsheet.viewmodels.BaseSheetViewModel;
import com.stripe.android.ui.core.Amount;
import com.stripe.android.ui.core.address.AddressFieldElementRepository;
import com.stripe.android.ui.core.elements.AddressSpec;
import com.stripe.android.ui.core.elements.AfterpayClearpayTextSpec;
import com.stripe.android.ui.core.elements.BankDropdownSpec;
import com.stripe.android.ui.core.elements.BankRepository;
import com.stripe.android.ui.core.elements.CountrySpec;
import com.stripe.android.ui.core.elements.EmailSpec;
import com.stripe.android.ui.core.elements.EmptyFormElement;
import com.stripe.android.ui.core.elements.EmptyFormSpec;
import com.stripe.android.ui.core.elements.FormElement;
import com.stripe.android.ui.core.elements.FormItemSpec;
import com.stripe.android.ui.core.elements.IbanSpec;
import com.stripe.android.ui.core.elements.IdentifierSpec;
import com.stripe.android.ui.core.elements.KlarnaCountrySpec;
import com.stripe.android.ui.core.elements.SaveForFutureUseSpec;
import com.stripe.android.ui.core.elements.SectionController;
import com.stripe.android.ui.core.elements.SectionElement;
import com.stripe.android.ui.core.elements.SectionFieldElement;
import com.stripe.android.ui.core.elements.SectionFieldSpec;
import com.stripe.android.ui.core.elements.SectionSingleFieldElement;
import com.stripe.android.ui.core.elements.SectionSpec;
import com.stripe.android.ui.core.elements.SimpleTextSpec;
import com.stripe.android.ui.core.elements.StaticTextSpec;
import com.stripe.android.ui.core.forms.resources.ResourceRepository;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TransformSpecToElements.kt */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u0007¢\u0006\u0002\u0010\u000eJ\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u0010JF\u0010\u000f\u001a\u00020\u0014*\u00020\u00152\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00052\b\u0010\u0016\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0002JR\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0010*\b\u0012\u0004\u0012\u00020\u001c0\u00102\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00052\b\u0010\u0016\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0002R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/stripe/android/ui/core/forms/TransformSpecToElements;", "", "resourceRepository", "Lcom/stripe/android/ui/core/forms/resources/ResourceRepository;", "initialValues", "", "Lcom/stripe/android/ui/core/elements/IdentifierSpec;", "", BaseSheetViewModel.SAVE_AMOUNT, "Lcom/stripe/android/ui/core/Amount;", "country", "saveForFutureUseInitialValue", "", "merchantName", "(Lcom/stripe/android/ui/core/forms/resources/ResourceRepository;Ljava/util/Map;Lcom/stripe/android/ui/core/Amount;Ljava/lang/String;ZLjava/lang/String;)V", "transform", "", "Lcom/stripe/android/ui/core/elements/FormElement;", "list", "Lcom/stripe/android/ui/core/elements/FormItemSpec;", "Lcom/stripe/android/ui/core/elements/SectionElement;", "Lcom/stripe/android/ui/core/elements/SectionSpec;", "currencyCode", "bankRepository", "Lcom/stripe/android/ui/core/elements/BankRepository;", "addressRepository", "Lcom/stripe/android/ui/core/address/AddressFieldElementRepository;", "Lcom/stripe/android/ui/core/elements/SectionFieldElement;", "Lcom/stripe/android/ui/core/elements/SectionFieldSpec;", "payments-ui-core_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class TransformSpecToElements {
    public static final int $stable = 8;
    private final Amount amount;
    private final String country;
    private final Map<IdentifierSpec, String> initialValues;
    private final String merchantName;
    private final ResourceRepository resourceRepository;
    private final boolean saveForFutureUseInitialValue;

    public TransformSpecToElements(ResourceRepository resourceRepository, Map<IdentifierSpec, String> initialValues, Amount amount, String str, boolean z, String merchantName) {
        Intrinsics.checkNotNullParameter(resourceRepository, "resourceRepository");
        Intrinsics.checkNotNullParameter(initialValues, "initialValues");
        Intrinsics.checkNotNullParameter(merchantName, "merchantName");
        this.resourceRepository = resourceRepository;
        this.initialValues = initialValues;
        this.amount = amount;
        this.country = str;
        this.saveForFutureUseInitialValue = z;
        this.merchantName = merchantName;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final List<FormElement> transform(List<? extends FormItemSpec> list) {
        EmptyFormElement emptyFormElement;
        Intrinsics.checkNotNullParameter(list, "list");
        List<? extends FormItemSpec> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        for (FormItemSpec formItemSpec : list2) {
            if (formItemSpec instanceof SaveForFutureUseSpec) {
                emptyFormElement = ((SaveForFutureUseSpec) formItemSpec).transform(this.saveForFutureUseInitialValue, this.merchantName);
            } else {
                Object[] objArr = 0;
                Object[] objArr2 = 0;
                Object[] objArr3 = 0;
                if (formItemSpec instanceof SectionSpec) {
                    SectionSpec sectionSpec = (SectionSpec) formItemSpec;
                    Map<IdentifierSpec, String> map = this.initialValues;
                    Amount amount = this.amount;
                    emptyFormElement = transform(sectionSpec, map, amount != null ? amount.getCurrencyCode() : null, this.country, this.resourceRepository.getBankRepository(), this.resourceRepository.getAddressRepository());
                } else if (formItemSpec instanceof StaticTextSpec) {
                    emptyFormElement = ((StaticTextSpec) formItemSpec).transform(this.merchantName);
                } else if (formItemSpec instanceof AfterpayClearpayTextSpec) {
                    AfterpayClearpayTextSpec afterpayClearpayTextSpec = (AfterpayClearpayTextSpec) formItemSpec;
                    Amount amount2 = this.amount;
                    if (amount2 == null) {
                        throw new IllegalArgumentException("Required value was null.".toString());
                    }
                    emptyFormElement = afterpayClearpayTextSpec.transform(amount2);
                } else {
                    if (!(formItemSpec instanceof EmptyFormSpec)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    emptyFormElement = new EmptyFormElement(objArr3 == true ? 1 : 0, objArr2 == true ? 1 : 0, 3, objArr == true ? 1 : 0);
                }
            }
            arrayList.add(emptyFormElement);
        }
        return arrayList;
    }

    private final SectionElement transform(SectionSpec sectionSpec, Map<IdentifierSpec, String> map, String str, String str2, BankRepository bankRepository, AddressFieldElementRepository addressFieldElementRepository) {
        List<SectionFieldElement> transform = transform(sectionSpec.getFields(), map, str, str2, bankRepository, addressFieldElementRepository);
        IdentifierSpec identifier = sectionSpec.getIdentifier();
        Integer title = sectionSpec.getTitle();
        List<SectionFieldElement> list = transform;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((SectionFieldElement) it.next()).sectionFieldErrorController());
        }
        return new SectionElement(identifier, transform, new SectionController(title, arrayList));
    }

    private final List<SectionFieldElement> transform(List<? extends SectionFieldSpec> list, Map<IdentifierSpec, String> map, String str, String str2, BankRepository bankRepository, AddressFieldElementRepository addressFieldElementRepository) {
        SectionSingleFieldElement transform;
        List<? extends SectionFieldSpec> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        for (SectionFieldSpec sectionFieldSpec : list2) {
            if (sectionFieldSpec instanceof EmailSpec) {
                transform = ((EmailSpec) sectionFieldSpec).transform(map.get(IdentifierSpec.Email.INSTANCE));
            } else if (sectionFieldSpec instanceof IbanSpec) {
                transform = ((IbanSpec) sectionFieldSpec).transform();
            } else if (sectionFieldSpec instanceof BankDropdownSpec) {
                transform = ((BankDropdownSpec) sectionFieldSpec).transform(bankRepository);
            } else if (sectionFieldSpec instanceof SimpleTextSpec) {
                transform = ((SimpleTextSpec) sectionFieldSpec).transform(map);
            } else if (sectionFieldSpec instanceof AddressSpec) {
                transform = ((AddressSpec) sectionFieldSpec).transform(map, addressFieldElementRepository);
            } else if (sectionFieldSpec instanceof CountrySpec) {
                transform = ((CountrySpec) sectionFieldSpec).transform(map.get(IdentifierSpec.Country.INSTANCE));
            } else {
                if (!(sectionFieldSpec instanceof KlarnaCountrySpec)) {
                    throw new NoWhenBranchMatchedException();
                }
                transform = ((KlarnaCountrySpec) sectionFieldSpec).transform(str, str2);
            }
            arrayList.add(transform);
        }
        return arrayList;
    }
}
