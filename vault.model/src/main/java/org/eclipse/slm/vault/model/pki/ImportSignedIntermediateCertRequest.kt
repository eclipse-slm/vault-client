package org.eclipse.slm.vault.model.pki

import com.fasterxml.jackson.annotation.JsonProperty

data class ImportSignedIntermediateCertRequest(

    @field:JsonProperty("certificate")
    val certificate: String

)