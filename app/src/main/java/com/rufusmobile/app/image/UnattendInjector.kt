package com.rufusmobile.app.image

class UnattendInjector {
    fun buildMinimalAutounattend(bypassTpmAndSecureBoot: Boolean): String = """
        <?xml version="1.0" encoding="utf-8"?>
        <unattend xmlns="urn:schemas-microsoft-com:unattend">
          <!-- bypassTpmAndSecureBoot=$bypassTpmAndSecureBoot -->
        </unattend>
    """.trimIndent()
}