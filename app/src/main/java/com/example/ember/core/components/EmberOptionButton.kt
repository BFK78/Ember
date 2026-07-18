package com.example.ember.core.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.ember.R
import com.example.ember.core.theme.EmberTheme
import com.example.ember.core.theme.emberColors
import com.example.ember.core.theme.emberType

enum class OptionState { Default, Pressed, Correct, WrongSelected, Dimmed }

@Composable
fun EmberOptionButton(
    label: String,
    state: OptionState,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val colors = MaterialTheme.emberColors
    val shape = RoundedCornerShape(16.dp)

    val background = when (state) {
        OptionState.Pressed -> colors.bgElevated
        OptionState.Correct -> colors.tintCorrect
        OptionState.WrongSelected -> colors.tintWrong
        else -> colors.bgSurface
    }
    val borderColor = when (state) {
        OptionState.Correct -> colors.correct
        OptionState.WrongSelected -> colors.wrong
        else -> colors.strokeSubtle
    }
    val borderWidth = when (state) {
        OptionState.Correct, OptionState.WrongSelected -> 1.5.dp
        else -> 1.dp
    }
    val clickable = state == OptionState.Default || state == OptionState.Pressed

    Row(
        modifier = modifier
            .fillMaxWidth()
            .alpha(if (state == OptionState.Dimmed) 0.4f else 1f)
            .heightIn(min = 60.dp)
            .clip(shape)
            .background(background)
            .border(borderWidth, borderColor, shape)
            .clickable(enabled = clickable, onClick = onClick)
            .padding(start = 20.dp, end = 18.dp, top = 18.dp, bottom = 18.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Text(
            text = label,
            style = MaterialTheme.emberType.uiOption,
            color = colors.textPrimary,
            modifier = Modifier.weight(1f),
        )
        when (state) {
            OptionState.Correct -> Icon(
                painter = painterResource(R.drawable.ic_check),
                contentDescription = stringResource(R.string.cd_correct_answer),
                tint = colors.correct,
                modifier = Modifier.size(20.dp),
            )
            OptionState.WrongSelected -> Icon(
                painter = painterResource(R.drawable.ic_cross),
                contentDescription = stringResource(R.string.cd_wrong_answer),
                tint = colors.wrong,
                modifier = Modifier.size(20.dp),
            )
            else -> Unit
        }
    }
}

@Preview(showBackground = true, backgroundColor = 0xFF0A0A0C, widthDp = 412)
@Composable
private fun EmberOptionButtonPreview() {
    EmberTheme {
        Column(
            modifier = Modifier
                .background(MaterialTheme.emberColors.bgBase)
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            EmberOptionButton("Paris", OptionState.Default, {})
            EmberOptionButton("Paris", OptionState.Pressed, {})
            EmberOptionButton("Paris", OptionState.Correct, {})
            EmberOptionButton("Paris", OptionState.WrongSelected, {})
            EmberOptionButton("Paris", OptionState.Dimmed, {})
        }
    }
}
