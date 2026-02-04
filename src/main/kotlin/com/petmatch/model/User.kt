package com.petmatch.model

import jakarta.persistence.CascadeType
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.EnumType
import jakarta.persistence.Enumerated
import jakarta.persistence.FetchType
import jakarta.persistence.OneToMany
import jakarta.persistence.OneToOne
import jakarta.persistence.Table

@Entity
@Table(name = "users")
class User(
    @Column(nullable = false)
    var name: String,
    var address: String? = null,
    @Column(nullable = false, unique = true)
    var cpf: String,
    var profession: String? = null,
    @Column(nullable = false, unique = true)
    var phone: String,
    @Column(nullable = false, unique = true)
    var email: String,
    @Column(nullable = false)
    var passwordHash: String,
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    var role: UserRole = UserRole.USER
) : AuditedEntity() {

    @OneToOne(mappedBy = "user", cascade = [CascadeType.ALL], fetch = FetchType.LAZY, optional = false)
    var preferences: UserPreferences? = null

    @OneToMany(mappedBy = "user", cascade = [CascadeType.ALL], orphanRemoval = true)
    var trustedDevices: MutableList<TrustedDevice> = mutableListOf()
}
