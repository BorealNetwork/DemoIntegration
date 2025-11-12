package com.borealnetwork.demointegration.ui.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Color.Companion.White
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.borealnetwork.demointegration.viewmodel.LoginViewModel
import com.borealnetwork.kmmuicore.domain.base.EMPTY_STRING
import com.borealnetwork.kmmuicore.ui.components.BoldText
import com.borealnetwork.kmmuicore.ui.components.EditTextBottomLabel
import com.borealnetwork.kmmuicore.ui.components.MediumText
import com.borealnetwork.kmmuicore.ui.components.PrimaryButton
import com.borealnetwork.kmmuicore.ui.theme.GrayLetterSeeAll
import org.jetbrains.compose.ui.tooling.preview.Preview


@Preview
@Composable
fun LoginViewCompose(
    loginClicked: (String, String) -> Unit = { _, _ -> },
    viewModel: LoginViewModel? = null
) {

    val scrollState = rememberScrollState()
    var email by rememberSaveable(stateSaver = TextFieldValue.Saver) {
        mutableStateOf(
            TextFieldValue(
                EMPTY_STRING
            )
        )
    }
    var psw by rememberSaveable(stateSaver = TextFieldValue.Saver) {
        mutableStateOf(
            TextFieldValue(
                EMPTY_STRING
            )
        )
    }
    val keyboardController = LocalSoftwareKeyboardController.current

    Scaffold(
        modifier = Modifier.fillMaxSize().windowInsetsPadding(WindowInsets.safeDrawing)
            .pointerInput(Unit) {
                detectTapGestures(onTap = {
                    keyboardController?.hide()
                })
            },
        topBar = {
        },
    ) {
        Column(
            modifier = Modifier.padding(it).fillMaxSize().background(White)
                .padding(horizontal = 30.dp).verticalScroll(scrollState)
        ) {

            BoldText(
                modifier = Modifier.padding(top = 30.dp).fillMaxWidth(),
                fontSize = 32.sp,
                color = Color.Black,
                text = "Bienvenido",
                textAlign = TextAlign.Center
            )
            MediumText(
                modifier = Modifier.padding(top = 30.dp).fillMaxWidth(),
                fontSize = 15.sp,
                color = GrayLetterSeeAll,
                text = "Inicia sesión para continuar",
                textAlign = TextAlign.Center
            )
            EditTextBottomLabel(
                modifier = Modifier.fillMaxWidth()
                    .padding(start = 8.dp, top = 20.dp, end = 8.dp, bottom = 20.dp),
                maxLength = 50,
                enabledCounter = true,
                singleLine = true,
                textSize = 20.sp,
                placeHolderText = "Ingrese su correo electrónico",
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                keyboardActions = KeyboardActions(
                    onNext = {
                        if (email.text.length >= 50) {
                            keyboardController?.hide()
                        }
                    }),
                value = email,
                onValueChange = {
                    email = it
                    if (it.text.length >= 50) {
                        keyboardController?.hide()
                    }

                })
            EditTextBottomLabel(
                modifier = Modifier.fillMaxWidth()
                    .padding(start = 8.dp, end = 8.dp, bottom = 20.dp),
                maxLength = 50,
                enabledCounter = true,
                singleLine = true,
                isPassword = true,
                textSize = 20.sp,
                placeHolderText = "Ingrese contraseña",
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                keyboardActions = KeyboardActions(
                    onNext = {
                        if (psw.text.length >= 50) {
                            keyboardController?.hide()
                        }
                    }),
                value = psw,
                onValueChange = {
                    psw = it
                    if (it.text.length >= 50) {
                        keyboardController?.hide()
                    }
                })


            PrimaryButton(
                modifier = Modifier.padding(top = 25.dp), text = "INICIAR SESION"
            ) {
                loginClicked(email.text, psw.text)
//                loginViewModel.login {
//                    navController.navigate(HomeClientScreen.HomeDefaultClientScreen.route)
//                }
            }
        }

    }
}