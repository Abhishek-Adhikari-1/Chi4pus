package com.chi4pus.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.zIndex
import com.chi4pus.navigation.BottomNavItem


@Composable
fun MyBottomNavigation(
    items: List<BottomNavItem>,
    favItemIndex: Int = 0,
    selectedGraph: String,
    onItemSelected: (BottomNavItem) -> Unit,
    onFabClick: () -> Unit
) {
    val favItem = items[favItemIndex]
    val isFabSelected = selectedGraph == favItem.graph

    Box(modifier = Modifier.fillMaxWidth()) {
        NavigationBar(
            modifier = Modifier
                .background(
                    color = MaterialTheme.colorScheme.surface,
                    shape = CurvedNavShape(radius = 80f)
                )
                .align(Alignment.BottomCenter),
            containerColor = MaterialTheme.colorScheme.surface
        ) {
            items.forEach { item ->
                if (item.graph == favItem.graph) {
                    NavigationBarItem(
                        icon = { Spacer(modifier = Modifier.size(0.dp)) },
                        label = { Text(
                            item.label,
                            fontWeight = if (isFabSelected) FontWeight.Bold else FontWeight.Normal,
                            style = TextStyle(
                                color = if (isFabSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface,
                            )
                        )},
                        selected = false,
                        onClick = {},
                        modifier = Modifier.offset(y = 7.dp)
                    )
                } else {
                    val isSelected = selectedGraph == item.graph

                    NavigationBarItem(
                        icon = {
                            if (isSelected)
                                Icon(
                                    painter = painterResource(item.activeIcon),
                                    contentDescription = item.label,
                                    tint = MaterialTheme.colorScheme.primary
                                )
                            else
                                Icon(
                                    painter = painterResource(item.icon),
                                    contentDescription = item.label,
                                    tint = MaterialTheme.colorScheme.onSurface
                                )
                        },
                        label = {
                            Text(
                                item.label,
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
                            )
                        },
                        selected = isSelected,
                        onClick = { onItemSelected(item) },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = MaterialTheme.colorScheme.primary,
                            unselectedIconColor = MaterialTheme.colorScheme.onSurface,
                            selectedTextColor = MaterialTheme.colorScheme.primary,
                            unselectedTextColor = MaterialTheme.colorScheme.onSurface,
                            indicatorColor = Color.Transparent
                        )
                    )
                }
            }
        }


        // Outer white circle (FAB background)
        Box(
            modifier = Modifier
                .size(75.dp)
                .align(Alignment.TopCenter)
                .offset(y = (-30).dp)
                .clip(CircleShape)
                .background(MaterialTheme.colorScheme.surface)
                .zIndex(3f)
        ) {
            // Inner circle
            Box(
                modifier = Modifier
                    .size(60.dp)
                    .offset(x = 7.5.dp,y = 7.5.dp)
                    .clip(CircleShape)
                    .background(
                        MaterialTheme.colorScheme.primary
                    )
                    .clickable { onFabClick() }
                    .zIndex(4f),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    painter = if (isFabSelected) painterResource(id = favItem.activeIcon) else painterResource(id = favItem.icon),
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier.size(28.dp),

                )
            }
        }
    }
}
