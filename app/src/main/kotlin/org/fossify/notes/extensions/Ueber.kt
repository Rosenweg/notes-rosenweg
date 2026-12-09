package org.fossify.notes.extensions

import org.fossify.commons.activities.BaseSimpleActivity
import org.fossify.commons.helpers.LICENSE_RTL
import org.fossify.commons.models.FAQItem
import org.fossify.notes.BuildConfig
import org.fossify.notes.R

/**
 * Ueber-Seite der App (Lizenzen und FAQ wie bisher). Aufgerufen aus dem Menue der Hauptansicht und
 * aus dem Rosenweg-Abschnitt der Einstellungen (RosenwegEinstellungen.einbinden).
 */
fun BaseSimpleActivity.launchAbout() {
    val licenses = LICENSE_RTL

    val faqItems = arrayListOf(
        FAQItem(
            title = org.fossify.commons.R.string.faq_1_title_commons,
            text = org.fossify.commons.R.string.faq_1_text_commons
        ),
        FAQItem(
            title = R.string.faq_1_title,
            text = R.string.faq_1_text
        )
    )

    if (resources.getBoolean(org.fossify.commons.R.bool.is_google_play_build)) {
        faqItems.add(
            FAQItem(
                title = org.fossify.commons.R.string.faq_2_title_commons,
                text = org.fossify.commons.R.string.faq_2_text_commons
            )
        )
        faqItems.add(
            FAQItem(
                title = org.fossify.commons.R.string.faq_6_title_commons,
                text = org.fossify.commons.R.string.faq_6_text_commons
            )
        )
        faqItems.add(
            FAQItem(
                title = org.fossify.commons.R.string.faq_7_title_commons,
                text = org.fossify.commons.R.string.faq_7_text_commons
            )
        )
        faqItems.add(
            FAQItem(
                title = org.fossify.commons.R.string.faq_10_title_commons,
                text = org.fossify.commons.R.string.faq_10_text_commons
            )
        )
    }

    startAboutActivity(
        appNameId = R.string.app_name,
        licenseMask = licenses,
        versionName = BuildConfig.VERSION_NAME,
        faqItems = faqItems,
        showFAQBeforeMail = true
    )
}
