package com.petmatch.model

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.EnumType
import jakarta.persistence.Enumerated
import jakarta.persistence.JoinColumn
import jakarta.persistence.OneToOne
import jakarta.persistence.Table

@Entity
@Table(name = "user_preferences")
class UserPreferences(
    @OneToOne
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    var user: User,
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    var theme: ThemePreference = ThemePreference.LIGHT,
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    var fontSize: FontSizePreference = FontSizePreference.MEDIUM,
    @Column(nullable = false)
    var highContrast: Boolean = false
) : AuditedEntity()
