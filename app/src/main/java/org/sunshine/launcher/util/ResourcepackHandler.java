package org.sunshine.launcher.util;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;

import org.sunshine.launcher.R;
import org.sunshine.launcher.core.minecraft.MinecraftImportIntents;
import org.sunshine.launcher.core.minecraft.MinecraftLauncher;
import org.sunshine.launcher.core.versions.GameVersion;
import org.sunshine.launcher.core.versions.VersionManager;
import org.sunshine.launcher.ui.dialogs.CustomAlertDialog;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ResourcepackHandler {

    private final Activity activity;
    private final MinecraftLauncher minecraftLauncher;

    public ResourcepackHandler(Activity activity, MinecraftLauncher minecraftLauncher) {
        this.activity = activity;
        this.minecraftLauncher = minecraftLauncher;
    }

    public void checkIntentForResourcepack() {
        Intent intent = activity.getIntent();
        if (!MinecraftImportIntents.isMinecraftResourceIntent(activity, intent)) {
            return;
        }
        if (MinecraftImportIntents.forwardToRunningMinecraft(activity, intent)) {
            return;
        }

        Uri data = intent.getData();
        if (data != null) {
            String displayPath = data.getPath() != null ? data.getPath() : data.toString();
            new CustomAlertDialog(activity)
                    .setTitleText(activity.getString(R.string.content_detected_title))
                    .setMessage(activity.getString(R.string.content_detected_message, displayPath))
                    .setPositiveButton(activity.getString(R.string.launch_now), (d) -> launchMinecraft(intent))
                    .setNegativeButton(activity.getString(R.string.launch_later), null)
                    .show();
        }
    }

    private void launchMinecraft(Intent intent) {
        ExecutorService executor = Executors.newSingleThreadExecutor();
        try {
            executor.execute(() -> {
                VersionManager versionManager = VersionManager.get(activity);
                GameVersion currentVersion = versionManager.getSelectedVersion();
                if (!activity.isFinishing() && !activity.isDestroyed()) {
                    minecraftLauncher.launch(intent, currentVersion);
                }
            });
        } finally {
            executor.shutdown();
        }
    }
}
