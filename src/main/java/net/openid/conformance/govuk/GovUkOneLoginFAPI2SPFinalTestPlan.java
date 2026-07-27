package net.openid.conformance.govuk;

import net.openid.conformance.fapi2spfinal.FAPI2MessageSigningFinalTestPlan;
import net.openid.conformance.plan.PublishTestPlan;
import net.openid.conformance.plan.TestPlan;
import net.openid.conformance.variant.AuthorizationRequestType;
import net.openid.conformance.variant.ClientAuthType;
import net.openid.conformance.variant.FAPI2AuthRequestMethod;
import net.openid.conformance.variant.FAPI2FinalOPProfile;
import net.openid.conformance.variant.FAPI2SenderConstrainMethod;
import net.openid.conformance.variant.FAPIOpenIDConnect;
import net.openid.conformance.variant.FAPIResponseMode;

import java.util.List;

@PublishTestPlan (
	testPlanName = "govuk-one-login-fapi2-test-plan",
	displayName = "GOV.UK One Login: FAPI2 test plan based on the FAPI2 Security Profile Final authorization server test",
	profile = TestPlan.ProfileNames.optest,
	specFamily = TestPlan.SpecFamilyNames.govuk
)
public class GovUkOneLoginFAPI2SPFinalTestPlan implements TestPlan {

	@Override
	public List<ModuleListEntry> testModulesWithVariants() {
		return List.of(
			new ModuleListEntry(
				FAPI2MessageSigningFinalTestPlan.testModules,
				List.of(
					new TestPlan.Variant(FAPIResponseMode.class, "plain_response"),
					new TestPlan.Variant(FAPIOpenIDConnect.class, "openid_connect"),
					new TestPlan.Variant(FAPI2AuthRequestMethod.class, "signed_non_repudiation"),
					new TestPlan.Variant(AuthorizationRequestType.class, "simple"),
					new TestPlan.Variant(FAPI2SenderConstrainMethod.class, "none") // TODO: remove this and the corresponding enum once DPoP supper
				)
			)
		);
	}
	@Override
	public List<Variant> variantsNotApplicable() {
		// FAPI2SPFinalTestPLan.FAPI2_VARIANTS_NOT_APPLICABLE
		return List.of(
			new Variant(FAPI2FinalOPProfile.class, "vci"),
			new Variant(FAPI2FinalOPProfile.class, "vci_haip"),
			new Variant(ClientAuthType.class, "client_attestation")
		);
	}
}
