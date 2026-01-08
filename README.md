# Foreigner-Friendly Rental Management System (Backend)

※ English description is provided first.
※ 日本語の説明は下部に記載しています。

## Overview
This project is a backend system designed for managing rental properties
that accept foreign residents.

Based on my prior experience with rental management systems,
the project focuses on adapting domain models and business workflows
to meet the requirements of the Japanese rental market,
including identity verification, contract review processes,
and Japan-specific rental fee structures.

The system is designed as a RESTful API,
assuming a future frontend-backend separated architecture.

---

## Target Users
- Foreign residents (students, working professionals)
- Property management companies
- Rental administrators

---

## Tech Stack
- Java 17
- Spring Boot
- MyBatis-Plus
- MySQL
- Redis
- Maven
- JWT Authentication
- MinIO Object Storage

---

## Key Features
- Rental property and room management
- Foreigner-friendly property identification
- Identity verification (passport / residence card)
- Lease review workflow
- Japan-specific initial rental fee management

---

## Key Improvements
- Extended identity verification to support passports and residence cards
- Added lease review workflow for application approval
- Adapted domain models to Japanese rental business requirements
- Organized initial rental fee structures such as deposit and key money

---

---

# 外国人入居者向け賃貸管理システム（バックエンド）

## 概要
本プロジェクトは、**外国人入居者を受け入れる賃貸物件**を対象とした  
賃貸管理・契約支援用のバックエンドシステムです。

これまでに関わった賃貸管理システムの設計経験をベースに、  
日本の賃貸業務要件に合わせて  
**業務モデルおよびデータ構造の再設計・改修**を行いました。

将来的なフロントエンド追加を想定し、  
本システムは REST API として設計されています。

---

## 主な対象ユーザー
- 外国人入居者（留学生・就労者）
- 不動産管理会社
- 賃貸管理担当者

---

## 技術スタック
- Java 17
- Spring Boot
- MyBatis-Plus
- MySQL
- Redis
- Maven
- JWT 認証
- MinIO（オブジェクトストレージ）

---

## 主な機能
- 物件・部屋情報管理
- 外国人入居可物件の識別
- 本人確認（在留カード・パスポート）
- 契約審査フロー対応
- 日本特有の初期費用管理（敷金・礼金等）

---

## 改修ポイント
- 在留カード・パスポート対応の本人確認モデルを設計
- 契約審査ステータスを追加
- 日本賃貸業務を考慮したデータ構造の再整理
- 既存構造を活かした最小変更による業務拡張

---

## Author
Maxine Yang
