package org.chevalierlabsas.kashier.home.presentation.components

import androidx.compose.runtime.Composable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.shape.RoundedCornerShape

import org.jetbrains.compose.resources.stringResource
import kashier.composeapp.generated.resources.Res
import kashier.composeapp.generated.resources.save_button_label


@Composable
fun SaveButton(
    modifier: Modifier = Modifier,
    onSave: () -> Unit
) {
    Button(
        modifier = modifier,
        onClick = onSave,
        shape = RoundedCornerShape(8.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = MaterialTheme.colorScheme.primary,
            contentColor = MaterialTheme.colorScheme.onPrimary,
        )
    ) {
        Text(stringResource(Res.string.save_button_label))
    }
}