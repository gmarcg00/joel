# -*- coding: utf-8 -*-

from odoo import models, fields, api


class gym(models.Model):
    _name = 'red_gimnasios.gym'
    _description = 'red_gimnasios.gym'
    _sql_constaints = [
        ('unique_name','unique(code)','El codigo debe ser unico')
    ]

    name = fields.Char()
    code = fields.Integer(size=5)
    capacity = fields.Float()

    member_ids = fields.One2many(
        'red_gimnasios.member',
        'gym_id'
    )