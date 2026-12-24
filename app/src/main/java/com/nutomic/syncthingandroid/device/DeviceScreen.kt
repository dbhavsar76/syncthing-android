package com.nutomic.syncthingandroid.device

import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.animation.rememberSplineBasedDecay
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.outlined.KeyboardArrowRight
import androidx.compose.material.icons.outlined.Abc
import androidx.compose.material.icons.outlined.AutoMode
import androidx.compose.material.icons.outlined.Category
import androidx.compose.material.icons.outlined.Check
import androidx.compose.material.icons.outlined.DeviceHub
import androidx.compose.material.icons.outlined.Devices
import androidx.compose.material.icons.outlined.Folder
import androidx.compose.material.icons.outlined.FolderZip
import androidx.compose.material.icons.outlined.Link
import androidx.compose.material.icons.outlined.Lock
import androidx.compose.material.icons.outlined.PauseCircle
import androidx.compose.material.icons.outlined.QrCodeScanner
import androidx.compose.material.icons.outlined.Refresh
import androidx.compose.material.icons.outlined.Share
import androidx.compose.material.icons.outlined.SortByAlpha
import androidx.compose.material.icons.outlined.Tag
import androidx.compose.material.icons.outlined.TextFields
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledIconButton
import androidx.compose.material3.FilledTonalIconButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LargeTopAppBar
import androidx.compose.material3.ListItem
import androidx.compose.material3.ListItemDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MenuDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.ScaffoldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import com.nutomic.syncthingandroid.R
import com.nutomic.syncthingandroid.util.isTelevision
import me.zhanghai.compose.preference.Preference
import me.zhanghai.compose.preference.SwitchPreference

@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun DeviceScreen(
    isCreate: Boolean,
    showExpertOptions: Boolean,
    formState: DeviceFormState,
    onFormStateChange: (DeviceFormState) -> Unit,
    onBack: () -> Unit,
) {
    val configuration = LocalConfiguration.current

    val scrollBehavior = TopAppBarDefaults.exitUntilCollapsedScrollBehavior(
        snapAnimationSpec = spring(stiffness = Spring.StiffnessMediumLow),
        flingAnimationSpec = rememberSplineBasedDecay()
    )


    Scaffold(
        modifier = if (configuration.isTelevision) Modifier else Modifier.nestedScroll(scrollBehavior.nestedScrollConnection),
        contentWindowInsets = ScaffoldDefaults.contentWindowInsets.only(WindowInsetsSides.Top + WindowInsetsSides.Horizontal),
        topBar = {
            val appBarTitle = stringResource(if (isCreate) R.string.add_device else R.string.edit_device)
            val actions = @Composable {
                FilledIconButton(
                    modifier = Modifier.padding(end = 12.dp)
                        .size(width = 64.dp, height = 40.dp),
                    onClick = {},
                ) {
                    Icon(
                        imageVector = Icons.Outlined.Check,
                        contentDescription = stringResource(if (isCreate) R.string.create else R.string.save_title)
                    )
                }
            }

            if (configuration.isTelevision) {
                TopAppBar(
                    title = { Text(appBarTitle) },
                    actions = { actions() },
                )
            } else {
                LargeTopAppBar(
                    title = { Text(appBarTitle) },
                    navigationIcon = {
                        IconButton(onClick = onBack) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                contentDescription = stringResource(id = R.string.back)
                            )
                        }
                    },
                    actions = { actions() },
                    scrollBehavior = scrollBehavior,
                )
            }
        }
    ) { paddingValues ->
        Column(
            Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .consumeWindowInsets(paddingValues)
                .imePadding()
                .verticalScroll(rememberScrollState())
                .navigationBarsPadding()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                OutlinedTextField(
                    modifier = Modifier.weight(1f),
                    value = formState.id,
                    onValueChange = { onFormStateChange(formState.copy(id = it)) },
                    readOnly = !isCreate,
                    leadingIcon = { Icon(imageVector = Icons.Outlined.Tag, contentDescription = null) },
                    label = { Text(stringResource(R.string.device_id)) },
                )
                if (isCreate && !configuration.isTelevision) {
                    FilledTonalIconButton(
                        modifier = Modifier
                            .padding(top = 8.dp)
                            .size(TextFieldDefaults.MinHeight),
                        onClick = {},
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.QrCodeScanner,
                            contentDescription = stringResource(R.string.scan_qr_code_description),
                        )
                    }
                } else if (!isCreate) {
                    FilledTonalIconButton(
                        modifier = Modifier
                            .padding(top = 8.dp)
                            .size(TextFieldDefaults.MinHeight),
                        onClick = {},
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.Share,
                            contentDescription = stringResource(R.string.share_device_id),
                        )
                    }
                }
            }

            if (isCreate) {
                Spacer(Modifier) // for adding extra gap for consistent spacing
                DiscoveredDevices()
            }

            OutlinedTextField(
                modifier = Modifier.fillMaxWidth(),
                value = formState.name,
                onValueChange = { onFormStateChange(formState.copy(name = it)) },
                leadingIcon = { Icon(imageVector = Icons.Outlined.TextFields, contentDescription = null) },
                label = { Text(stringResource(R.string.name)) },
                singleLine = true,
            )

            OutlinedTextField(
                modifier = Modifier.fillMaxWidth(),
                value = formState.group,
                onValueChange = { onFormStateChange(formState.copy(group = it)) },
                leadingIcon = { Icon(imageVector = Icons.Outlined.Category, contentDescription = null) },
                label = { Text(stringResource(R.string.group)) },
                singleLine = true,
            )

            OutlinedTextField(
                modifier = Modifier.fillMaxWidth(),
                value = formState.addresses,
                onValueChange = { onFormStateChange(formState.copy(addresses = it)) },
                leadingIcon = { Icon(imageVector = Icons.Outlined.Link, contentDescription = null) },
                label = { Text(stringResource(R.string.addresses)) },
            )

            Spacer(Modifier) // for adding extra gap for consistent spacing
            FoldersShare()

            Spacer(Modifier) // for adding extra gap for consistent spacing
            FormGroup {
                if (showExpertOptions) {
                    CompressionPreference(
                        value = formState.compression,
                        onValueChange = { onFormStateChange(formState.copy(compression = it)) },
                    )
                    HorizontalDivider()
                }
                SwitchPreference(
                    value = formState.introducer,
                    onValueChange = { onFormStateChange(formState.copy(introducer = it)) },
                    icon = { Icon(imageVector = Icons.Outlined.Devices, contentDescription = null) },
                    title = { Text(stringResource(R.string.introducer)) },
                )
                HorizontalDivider()
                SwitchPreference(
                    value = formState.autoAccept,
                    onValueChange = { onFormStateChange(formState.copy(autoAccept = it)) },
                    icon = { Icon(imageVector = Icons.Outlined.AutoMode, contentDescription = null) },
                    title = { Text(stringResource(R.string.autoAcceptFolders)) },
                )
                HorizontalDivider()
                SwitchPreference(
                    value = formState.pause,
                    onValueChange = { onFormStateChange(formState.copy(pause = it)) },
                    icon = { Icon(imageVector = Icons.Outlined.PauseCircle, contentDescription = null) },
                    title = { Text(stringResource(R.string.pause_device)) },
                )
                HorizontalDivider()
                SwitchPreference(
                    value = formState.untrusted,
                    onValueChange = { onFormStateChange(formState.copy(untrusted = it)) },
                    icon = { Icon(imageVector = Icons.Outlined.Lock, contentDescription = null) },
                    title = { Text(stringResource(R.string.untrusted_device)) },
                    summary = { Text(stringResource(R.string.untrusted_device_explanation)) },
                )
            }
        }
    }
}

@Composable
private fun DiscoveredDevices() {
    FormGroup(color = MaterialTheme.colorScheme.secondaryContainer) {
        ListItem(
            leadingContent = {
                Icon(imageVector = Icons.Outlined.DeviceHub, contentDescription = null)
            },
            headlineContent = {
                Text(
                    text = stringResource(R.string.discovered_devices_title),
                    style = MaterialTheme.typography.titleSmall,
                )
            },
            supportingContent = {
                // if empty
                Text(stringResource(R.string.discovered_device_list_empty, stringResource(R.string.url_syncthing_homepage)))
            },
            trailingContent = {
                IconButton(onClick = {}) {
                    Icon(
                        imageVector = Icons.Outlined.Refresh,
                        contentDescription = stringResource(R.string.refresh),
                    )
                }
            },
            colors = ListItemDefaults.colors(
                containerColor = Color.Transparent,
                leadingIconColor = MaterialTheme.colorScheme.onSecondaryContainer,
                headlineColor = MaterialTheme.colorScheme.onSecondaryContainer,
                trailingIconColor = MaterialTheme.colorScheme.onSecondaryContainer,
                supportingColor = MaterialTheme.colorScheme.onSecondaryContainer,
            )
        )
    }
}

@Composable
private fun FoldersShare() {
    FormGroup {
        ListItem(
            leadingContent = {
                Icon(imageVector = Icons.Outlined.Folder, contentDescription = null)
            },
            headlineContent = {
                Text(stringResource(R.string.folders))
            },
            supportingContent = {
                Text(stringResource(R.string.folders_list_empty))
            },
            trailingContent = {
                Icon(imageVector = Icons.AutoMirrored.Outlined.KeyboardArrowRight, contentDescription = null)
            },
            colors = ListItemDefaults.colors(containerColor = Color.Transparent)
        )
    }
}

@Composable
private fun CompressionPreference(
    value: Compression,
    onValueChange: (Compression) -> Unit,
) {
    var menuOpen by rememberSaveable { mutableStateOf(false) }
    val colors = MaterialTheme.colorScheme

    Preference(
        icon = { Icon(imageVector = Icons.Outlined.FolderZip, contentDescription = null) },
        title = { Text(stringResource(R.string.compression)) },
        onClick = { menuOpen = true },
        widgetContainer = {
            Box(Modifier.padding(horizontal = 16.dp)) {
                Text(
                    text = stringResource(value.label),
                    style = MaterialTheme.typography.bodyMedium,
                    color = colors.onSurfaceVariant
                )
                DropdownMenu(
                    expanded = menuOpen,
                    onDismissRequest = { menuOpen = false },
                    shape = RoundedCornerShape(16.dp),
                    containerColor = colors.surfaceContainerLow,
                ) {
                    Compression.entries.forEachIndexed { index, entry ->
                        val isSelected = value == entry
                        if (index != 0) Spacer(Modifier.height(4.dp))
                        DropdownMenuItem(
                            modifier = Modifier.padding(horizontal = 8.dp)
                                .clip(RoundedCornerShape(8.dp))
                                .background(
                                    if (isSelected) colors.tertiaryContainer
                                    else Color.Transparent
                                )
                                .semantics { selected = isSelected },
                            text = { Text(stringResource(entry.label)) },
                            trailingIcon = {
                                if (isSelected) {
                                    Icon(
                                        modifier = Modifier.size(20.dp),
                                        imageVector = Icons.Outlined.Check,
                                        contentDescription = null,
                                    )
                                }
                            },
                            colors = if (isSelected) {
                                MenuDefaults.itemColors(
                                    textColor = colors.onTertiaryContainer,
                                    trailingIconColor = colors.onTertiaryContainer,
                                )
                            } else MenuDefaults.itemColors(),
                            onClick = {
                                onValueChange(entry)
                                menuOpen = false
                            }
                        )
                    }
                }
            }
        },
    )
}

@Composable
private fun FormGroup(
    color: Color = MaterialTheme.colorScheme.surfaceContainer,
    content: @Composable ColumnScope.() -> Unit,
) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        color = color,
    ) {
        Column(content = content)
    }
}