package com.petmatch.model

enum class UserRole { USER, ADMIN }

enum class ThemePreference { LIGHT, DARK }
enum class FontSizePreference { SMALL, MEDIUM, LARGE }

enum class PostStatus { LOST, FOUND, CARE, RESOLVED, URGENT }
enum class OccurrenceType { PERDI, ENCONTREI }
enum class ClaimStatus { PENDENTE, APROVADA, REJEITADA }

enum class Species { CACHORRO, GATO, OUTRO }
enum class PetSize { PEQUENO, MEDIO, GRANDE }
enum class AgeRange { FILHOTE, ADULTO, IDOSO }
enum class Sex { MACHO, FEMEA }

enum class DonationStatus { ACTIVE, PAUSED, COMPLETED }

enum class WalletTransactionType { EARN, REDEEM }
enum class CouponStatus { ACTIVE, USED, EXPIRED }

enum class NotificationType { MATCH, COMMENT, HELP, RESOLVED, MENTION, COMMUNITY, PATINHA, DONATION }
enum class NotificationPriority { HIGH, NORMAL }
